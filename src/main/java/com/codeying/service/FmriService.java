package com.codeying.service;

import com.codeying.entity.Fmri;

public interface FmriService extends MyService<Fmri> {

    /**
     * 异步启动识别流程。
     */
    void startAsyncRecognition(Fmri fmri);
}
