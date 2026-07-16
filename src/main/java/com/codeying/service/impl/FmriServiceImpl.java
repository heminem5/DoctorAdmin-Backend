package com.codeying.service.impl;

import com.codeying.App;
import com.codeying.component.ai.FmriAiClient;
import com.codeying.entity.Fmri;
import com.codeying.mapper.FmriMapper;
import com.codeying.service.FmriService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.io.File;
import java.nio.file.Paths;
import java.util.Date;
import java.util.Map;

@Service
public class FmriServiceImpl extends AbsServiceImpl<FmriMapper, Fmri> implements FmriService {

    private static final Logger log = LoggerFactory.getLogger(FmriServiceImpl.class);
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    @Autowired
    private FmriAiClient fmriAiClient;

    @Override
    @Async
    public void startAsyncRecognition(Fmri fmri) {
        String id = fmri.getId();
        try {
            Fmri running = new Fmri();
            running.setId(id);
            running.setStatus("RUNNING");
            updateById(running);

            File file = Paths.get(App.fileUploadPath, fmri.getImage()).toFile();
            if (!file.exists() || file.isDirectory()) {
                throw new IllegalStateException("file not found: " + file.getAbsolutePath());
            }

            log.info("[AI] start predict id={} file={}", id, file.getAbsolutePath());

            Map<String, Object> result = fmriAiClient.predict(file);
            Fmri done = new Fmri();
            done.setId(id);
            done.setFinishtime(new Date());

            if (CollectionUtils.isEmpty(result)) {
                done.setStatus("FAILED");
                done.setResultJson("{}");
                updateById(done);
                return;
            }

            Map<String, Object> payload = result;
            Object dataObj = result.get("data");
            if (dataObj instanceof Map) {
                // 如果返回结构是 {code:200,data:{...}}，解开 data
                payload = (Map<String, Object>) dataObj;
            }

            // 支持新格式：predicted_label, probability_mdd, diagnosis
            Object label = payload.get("predicted_label");
            if (label == null) {
                label = payload.get("label");
            }
            
            Object probability = payload.get("probability_mdd");
            if (probability == null) {
                probability = payload.get("probability");
            }
            
            // 提取诊断信息
            Object diagnosis = payload.get("diagnosis");

            boolean hasLabel = label != null;
            if (hasLabel) {
                done.setStatus("SUCCESS");
                done.setResultLabel(String.valueOf(label));
                done.setResultScore(probability == null ? "" : String.valueOf(probability));
                // 如果有诊断信息，可以放到 remark 字段
                if (diagnosis != null) {
                    done.setRemark(String.valueOf(diagnosis));
                }
            } else {
                done.setStatus("FAILED");
            }

            try {
                done.setResultJson(OBJECT_MAPPER.writeValueAsString(payload));
            } catch (Exception e) {
                done.setResultJson(result.toString());
            }
            log.info("[AI] done predict id={} status={} label={} probability={} raw={}",
                    id, done.getStatus(), done.getResultLabel(), done.getResultScore(), done.getResultJson());
            updateById(done);
        } catch (Exception e) {
            log.error("[AI] predict failed id=" + id, e);
            Fmri failed = new Fmri();
            failed.setId(id);
            failed.setStatus("FAILED");
            failed.setResultJson(e.getMessage());
            failed.setFinishtime(new Date());
            updateById(failed);
        }
    }
}
