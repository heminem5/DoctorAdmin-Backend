package com.codeying.service.impl;

import com.codeying.mapper.DoctorAdviceMapper;
import com.codeying.entity.DoctorAdvice;
import com.codeying.service.DoctorAdviceService;
import org.springframework.stereotype.Service;

import java.util.List;
/** 服务实现类 */
@Service
public class DoctorAdviceServiceImpl extends AbsServiceImpl<DoctorAdviceMapper, DoctorAdvice>
    implements DoctorAdviceService {

  @Override
  public List<DoctorAdvice> sqlSelectList(DoctorAdvice qo) {
    return baseMapper.sqlSelectList(qo);
  }

  @Override
  public int sqlDeleteById(String id) {
    return baseMapper.sqlDeleteById(id);
  }

  @Override
  public int sqlUpdate(DoctorAdvice e) {
    return baseMapper.sqlUpdate(e);
  }

  @Override
  public int sqlSave(DoctorAdvice e) {
    return baseMapper.sqlSave(e);
  }
}

