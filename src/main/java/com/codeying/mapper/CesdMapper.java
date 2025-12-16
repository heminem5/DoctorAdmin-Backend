package com.codeying.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.codeying.entity.Cesd;
import java.util.List;
/** CES-D量表 mybatisPlus提供接口，自动实现了各种单表操作 */
public interface CesdMapper extends BaseMapper<Cesd> {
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

