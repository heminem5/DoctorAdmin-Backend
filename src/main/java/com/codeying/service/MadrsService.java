package com.codeying.service;

import com.codeying.entity.Madrs;
import java.util.List;
/** 服务类 */
public interface MadrsService extends MyService<Madrs> {
  /**
   * 查询
   *
   * @param qo
   * @return
   */
  List<Madrs> sqlSelectList(Madrs qo);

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
  int sqlUpdate(Madrs e);

  /**
   * 保存
   *
   * @param e
   * @return
   */
  int sqlSave(Madrs e);
}

