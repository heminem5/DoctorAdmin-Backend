package com.codeying.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.codeying.entity.Madrs;
import java.util.List;
/** MADRS量表 mybatisPlus提供接口，自动实现了各种单表操作 */
public interface MadrsMapper extends BaseMapper<Madrs> {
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

