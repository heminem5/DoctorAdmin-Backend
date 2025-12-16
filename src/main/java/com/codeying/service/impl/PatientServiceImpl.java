package com.codeying.service.impl;

import com.codeying.mapper.PatientMapper;
import com.codeying.entity.Patient;
import com.codeying.service.PatientService;
import org.springframework.stereotype.Service;

import java.util.List;
/** 服务实现类 */
@Service
public class PatientServiceImpl extends AbsServiceImpl<PatientMapper, Patient>
    implements PatientService {

  @Override
  public List<Patient> sqlSelectList(Patient qo) {
    return baseMapper.sqlSelectList(qo);
  }

  @Override
  public int sqlDeleteById(String id) {
    return baseMapper.sqlDeleteById(id);
  }

  @Override
  public int sqlUpdate(Patient e) {
    return baseMapper.sqlUpdate(e);
  }

  @Override
  public int sqlSave(Patient e) {
    return baseMapper.sqlSave(e);
  }
}

