package com.codeying.service.impl;

import com.codeying.mapper.MadrsMapper;
import com.codeying.entity.Madrs;
import com.codeying.service.MadrsService;
import org.springframework.stereotype.Service;

import java.util.List;
/** 服务实现类 */
@Service
public class MadrsServiceImpl extends AbsServiceImpl<MadrsMapper, Madrs> implements MadrsService {

  @Override
  public List<Madrs> sqlSelectList(Madrs qo) {
    return baseMapper.sqlSelectList(qo);
  }

  @Override
  public int sqlDeleteById(String id) {
    return baseMapper.sqlDeleteById(id);
  }

  @Override
  public int sqlUpdate(Madrs e) {
    return baseMapper.sqlUpdate(e);
  }

  @Override
  public int sqlSave(Madrs e) {
    return baseMapper.sqlSave(e);
  }
}

