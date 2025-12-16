package com.codeying.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import java.util.List;

import java.io.Serializable;
/** PHQ量表实体类 */
@TableName("tb_phq")
public class Phq implements Serializable {

  /** 主键 */
  @TableId private String id;

  /** 测试时间 */
  @TableField("createtime")
  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
  private Date createtime;

  /** 测试人 */
  @TableField("cesr")
  private String cesr;

  @TableField(exist = false)
  private Patient cesrFrn;
  /** 做事提不起劲没兴趣 */
  @TableField("s1")
  private String s1;

  /** 感到心情低落沮丧 */
  @TableField("s2")
  private String s2;

  /** 入睡难睡不安稳 */
  @TableField("s3")
  private String s3;

  /** 感觉疲倦没活力 */
  @TableField("s4")
  private String s4;

  /** 食欲不振或吃太多 */
  @TableField("s5")
  private String s5;

  /** 觉得自己很糟 */
  @TableField("s6")
  private String s6;

  /** 对事物专注有困难 */
  @TableField("s7")
  private String s7;

  /** 动作或说话速度缓 */
  @TableField("s8")
  private String s8;

  /** 有死或伤害自己的念头 */
  @TableField("s9")
  private String s9;

  /** 总分 */
  @TableField("score")
  private Integer score;

  /** 结果 */
  @TableField("jieg")
  private String jieg;

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public Date getCreatetime() {
    return createtime;
  }

  public void setCreatetime(Date createtime) {
    this.createtime = createtime;
  }

  public String getCesr() {
    return cesr;
  }

  public void setCesr(String cesr) {
    this.cesr = cesr;
  }

  public Patient getCesrFrn() {
    return cesrFrn;
  }

  public void setCesrFrn(Patient v) {
    this.cesrFrn = v;
  }

  public String getS1() {
    return s1;
  }

  public void setS1(String s1) {
    this.s1 = s1;
  }

  public String getS2() {
    return s2;
  }

  public void setS2(String s2) {
    this.s2 = s2;
  }

  public String getS3() {
    return s3;
  }

  public void setS3(String s3) {
    this.s3 = s3;
  }

  public String getS4() {
    return s4;
  }

  public void setS4(String s4) {
    this.s4 = s4;
  }

  public String getS5() {
    return s5;
  }

  public void setS5(String s5) {
    this.s5 = s5;
  }

  public String getS6() {
    return s6;
  }

  public void setS6(String s6) {
    this.s6 = s6;
  }

  public String getS7() {
    return s7;
  }

  public void setS7(String s7) {
    this.s7 = s7;
  }

  public String getS8() {
    return s8;
  }

  public void setS8(String s8) {
    this.s8 = s8;
  }

  public String getS9() {
    return s9;
  }

  public void setS9(String s9) {
    this.s9 = s9;
  }

  public Integer getScore() {
    return score;
  }

  public void setScore(Integer score) {
    this.score = score;
  }

  public String getJieg() {
    return jieg;
  }

  public void setJieg(String jieg) {
    this.jieg = jieg;
  }
}

