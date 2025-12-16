package com.codeying.service;

import com.codeying.entity.Phq;
import java.util.List;
/** 服务类 */
public interface PhqService extends MyService<Phq> {
  /**
   * 查询
   *
   * @param qo
   * @return
   */
  List<Phq> sqlSelectList(Phq qo);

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
  int sqlUpdate(Phq e);

  /**
   * 保存
   *
   * @param e
   * @return
   */
  int sqlSave(Phq e);
}

