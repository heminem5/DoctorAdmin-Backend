package com.codeying.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.codeying.entity.Patient;
import java.util.List;
/** 患者 mybatisPlus提供接口，自动实现了各种单表操作 */
public interface PatientMapper extends BaseMapper<Patient> {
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

