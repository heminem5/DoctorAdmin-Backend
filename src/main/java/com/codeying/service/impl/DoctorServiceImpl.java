package com.codeying.service.impl;

import com.codeying.mapper.DoctorMapper;
import com.codeying.entity.Doctor;
import com.codeying.service.DoctorService;
import org.springframework.stereotype.Service;

import java.util.List;
/** 服务实现类 */
@Service
public class DoctorServiceImpl extends AbsServiceImpl<DoctorMapper, Doctor>
    implements DoctorService {

  @Override
  public List<Doctor> sqlSelectList(Doctor qo) {
    return baseMapper.sqlSelectList(qo);
  }

  @Override
  public int sqlDeleteById(String id) {
    return baseMapper.sqlDeleteById(id);
  }

  @Override
  public int sqlUpdate(Doctor e) {
    return baseMapper.sqlUpdate(e);
  }

  @Override
  public int sqlSave(Doctor e) {
    return baseMapper.sqlSave(e);
  }
}

