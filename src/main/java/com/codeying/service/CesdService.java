package com.codeying.service;

import com.codeying.entity.Cesd;
import java.util.List;
/** 服务类 */
public interface CesdService extends MyService<Cesd> {
  /**
   * 查询
   *
   * @param qo
   * @return
   */
  List<Cesd> sqlSelectList(Cesd qo);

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
  int sqlUpdate(Cesd e);

  /**
   * 保存
   *
   * @param e
   * @return
   */
  int sqlSave(Cesd e);
}

