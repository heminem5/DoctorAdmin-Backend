package com.codeying.service;

import com.codeying.entity.Patient;
import java.util.List;
/** 服务类 */
public interface PatientService extends MyService<Patient> {
  /**
   * 查询
   *
   * @param qo
   * @return
   */
  List<Patient> sqlSelectList(Patient qo);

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
  int sqlUpdate(Patient e);

  /**
   * 保存
   *
   * @param e
   * @return
   */
  int sqlSave(Patient e);
}

