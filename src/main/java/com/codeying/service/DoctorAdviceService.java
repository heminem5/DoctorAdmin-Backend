package com.codeying.service;

import com.codeying.entity.DoctorAdvice;
import java.util.List;
/** 服务类 */
public interface DoctorAdviceService extends MyService<DoctorAdvice> {
  /**
   * 查询
   *
   * @param qo
   * @return
   */
  List<DoctorAdvice> sqlSelectList(DoctorAdvice qo);

  /**
   * 删掉
   *
   * @param id
   * @return
   */
  int sqlDeleteById(String id);

  /**
   * 更新
   *
   * @param e
   * @return
   */
  int sqlUpdate(DoctorAdvice e);

  /**
   * 保存
   *
   * @param e
   * @return
   */
  int sqlSave(DoctorAdvice e);
}

