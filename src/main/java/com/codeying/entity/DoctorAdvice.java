package com.codeying.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import java.util.List;

import java.io.Serializable;
/** 医生建议实体类 */
@TableName("tb_doctorAdvice")
public class DoctorAdvice implements Serializable {

  /** 主键 */
  @TableId private String id;

  /** 医生 */
  @TableField("doid")
  private String doid;

  @TableField(exist = false)
  private Doctor doidFrn;
  /** 患者 */
  @TableField("huanz")
  private String huanz;

  @TableField(exist = false)
  private Patient huanzFrn;
  /** 建议 */
  @TableField("jiany")
  private String jiany;

  /** 建议详情 */
  @TableField("xiangq")
  private String xiangq;

  /** 建议时间 */
  @TableField("createtime")
  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
  private Date createtime;

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getDoid() {
    return doid;
  }

  public void setDoid(String doid) {
    this.doid = doid;
  }

  public Doctor getDoidFrn() {
    return doidFrn;
  }

  public void setDoidFrn(Doctor v) {
    this.doidFrn = v;
  }

  public String getHuanz() {
    return huanz;
  }

  public void setHuanz(String huanz) {
    this.huanz = huanz;
  }

  public Patient getHuanzFrn() {
    return huanzFrn;
  }

  public void setHuanzFrn(Patient v) {
    this.huanzFrn = v;
  }

  public String getJiany() {
    return jiany;
  }

  public void setJiany(String jiany) {
    this.jiany = jiany;
  }

  public String getXiangq() {
    return xiangq;
  }

  public void setXiangq(String xiangq) {
    this.xiangq = xiangq;
  }

  public Date getCreatetime() {
    return createtime;
  }

  public void setCreatetime(Date createtime) {
    this.createtime = createtime;
  }
}

