package com.codeying.service;

import com.codeying.entity.Doctor;
import java.util.List;
/** 服务类 */
public interface DoctorService extends MyService<Doctor> {
  /**
   * 查询
   *
   * @param qo
   * @return
   */
  List<Doctor> sqlSelectList(Doctor qo);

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
  int sqlUpdate(Doctor e);

  /**
   * 保存
   *
   * @param e
   * @return
   */
  int sqlSave(Doctor e);
}

