package com.codeying.component.config;

import com.codeying.App;
import com.codeying.component.ApiResult;
import com.codeying.component.utils.CommonUtils;
import com.codeying.controller.BaseController;
import com.codeying.entity.Fmri;
import com.codeying.service.FmriService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import java.io.*;
import java.net.URLEncoder;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/file")
public class FileController extends BaseController {

    @Autowired
    private FmriService fmriService;

    /**
     * 文件上传
     */
    @PostMapping("/upload")
    @ResponseBody
    public ApiResult upload(@RequestParam("file") MultipartFile file){
        String fileid = CommonUtils.upload(file);
        return ApiResult.successData(fileid);
    }

    /**
     * 文件上传并触发异步识别（携带patientId）。
     */
    @PostMapping("/uploadAndRecognize")
    @ResponseBody
    public ApiResult uploadAndRecognize(@RequestParam("file") MultipartFile file,
                                        @RequestParam("patientId") String patientId,
                                        @RequestParam(value = "remark", required = false) String remark) {
        if (file == null || file.isEmpty()) {
            return ApiResult.fail("文件为空");
        }
        if (patientId == null || "".equals(patientId.trim())) {
            return ApiResult.fail("patientId不能为空");
        }

        String fileid = CommonUtils.upload(file);

        Fmri fmri = new Fmri();
        fmri.setId(CommonUtils.newId());
        fmri.setHuanz(patientId);
        fmri.setImage(fileid);
        fmri.setRemark(remark);
        fmri.setStatus("PENDING");
        fmri.setCreatetime(new Date());
        fmriService.save(fmri);

        fmriService.startAsyncRecognition(fmri);

        Map<String, String> data = new HashMap<>();
        data.put("id", fmri.getId());
        data.put("fileid", fileid);
        data.put("status", fmri.getStatus());
        return ApiResult.successData(data);
    }

    /**
     * 根据文件名下载文件
     *
     * @param fileid 文件名
     */
    @GetMapping("/downloadById")
    public void downloadById(String fileid) throws IOException {
        // 文件编码 处理文件名中的 '+'、' ' 特殊字符
        String encoderName = URLEncoder.encode(fileid, "UTF-8")
                .replace("+", "%20")
                .replace("%2B", "+");
        resp.addHeader("Content-Disposition", "attachment; filename=" + fileid);
        resp.setContentType("multipart/form-data" + ";charset=UTF-8");
        resp.addHeader("Accept-Ranges", "bytes");
        String path = App.fileUploadPath + fileid;
        System.out.println("文件被申请下载"+path);
        File file = new File(path);
        if (!file.exists() || file.isDirectory()) {
            System.out.println("文件不存在:" + path);
            path = System.getProperty("user.dir") + "\\src\\main\\resources\\assets\\notfund.png";
        }
        FileInputStream fileInputStream = new FileInputStream(path);
        int len = 0;
        byte[] bytes = new byte[1024];
        ServletOutputStream servletOutputStream = resp.getOutputStream();
        while ((len = fileInputStream.read(bytes)) > 0) {
            servletOutputStream.write(bytes, 0, len);
        }
        //关闭资源
        servletOutputStream.close();
        fileInputStream.close();
    }

}
