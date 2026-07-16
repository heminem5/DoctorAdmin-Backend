package com.codeying.service.impl;

import com.codeying.entity.Article;
import com.codeying.mapper.ArticleMapper;
import com.codeying.service.ArticleService;
import org.springframework.stereotype.Service;

@Service
public class ArticleServiceImpl extends AbsServiceImpl<ArticleMapper, Article> implements ArticleService {
}
