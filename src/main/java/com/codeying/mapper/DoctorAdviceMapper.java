package com.codeying.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.codeying.entity.DoctorAdvice;
import java.util.List;
/** 医生建议 mybatisPlus提供接口，自动实现了各种单表操作 */
public interface DoctorAdviceMapper extends BaseMapper<DoctorAdvice> {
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

