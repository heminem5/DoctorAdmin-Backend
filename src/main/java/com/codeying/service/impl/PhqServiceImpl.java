package com.codeying.service.impl;

import com.codeying.mapper.PhqMapper;
import com.codeying.entity.Phq;
import com.codeying.service.PhqService;
import org.springframework.stereotype.Service;

import java.util.List;
/** 服务实现类 */
@Service
public class PhqServiceImpl extends AbsServiceImpl<PhqMapper, Phq> implements PhqService {

  @Override
  public List<Phq> sqlSelectList(Phq qo) {
    return baseMapper.sqlSelectList(qo);
  }

  @Override
  public int sqlDeleteById(String id) {
    return baseMapper.sqlDeleteById(id);
  }

  @Override
  public int sqlUpdate(Phq e) {
    return baseMapper.sqlUpdate(e);
  }

  @Override
  public int sqlSave(Phq e) {
    return baseMapper.sqlSave(e);
  }
}

