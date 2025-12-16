package com.codeying.service.impl;

import com.codeying.mapper.CesdMapper;
import com.codeying.entity.Cesd;
import com.codeying.service.CesdService;
import org.springframework.stereotype.Service;

import java.util.List;
/** 服务实现类 */
@Service
public class CesdServiceImpl extends AbsServiceImpl<CesdMapper, Cesd> implements CesdService {

  @Override
  public List<Cesd> sqlSelectList(Cesd qo) {
    return baseMapper.sqlSelectList(qo);
  }

  @Override
  public int sqlDeleteById(String id) {
    return baseMapper.sqlDeleteById(id);
  }

  @Override
  public int sqlUpdate(Cesd e) {
    return baseMapper.sqlUpdate(e);
  }

  @Override
  public int sqlSave(Cesd e) {
    return baseMapper.sqlSave(e);
  }
}

