package com.codeying.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import java.util.List;

import java.io.Serializable;
/** CES-D量表实体类 */
@TableName("tb_cesd")
public class Cesd implements Serializable {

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
  /** 因小事而烦恼 */
  @TableField("s1")
  private String s1;

  /** 不想吃东西胃口差 */
  @TableField("s2")
  private String s2;

  /** 即时有人帮仍苦闷 */
  @TableField("s3")
  private String s3;

  /** 觉得不如多数人好 */
  @TableField("s4")
  private String s4;

  /** 做事无法集中注意 */
  @TableField("s5")
  private String s5;

  /** 感到情绪低落 */
  @TableField("s6")
  private String s6;

  /** 做任何事都很费力 */
  @TableField("s7")
  private String s7;

  /** 感觉前途没有希望 */
  @TableField("s8")
  private String s8;

  /** 我的生活是失败的 */
  @TableField("s9")
  private String s9;

  /** 感到害怕 */
  @TableField("s10")
  private String s10;

  /** 睡眠不好 */
  @TableField("s11")
  private String s11;

  /** 感到不高兴 */
  @TableField("s12")
  private String s12;

  /** 比平时说话要少 */
  @TableField("s13")
  private String s13;

  /** 感到孤单 */
  @TableField("s14")
  private String s14;

  /** 人们对我不太好 */
  @TableField("s15")
  private String s15;

  /** 生活没有意思 */
  @TableField("s16")
  private String s16;

  /** 我曾哭泣 */
  @TableField("s17")
  private String s17;

  /** 我感到忧愁 */
  @TableField("s18")
  private String s18;

  /** 感到人们不喜欢我 */
  @TableField("s19")
  private String s19;

  /** 无法继续生活 */
  @TableField("s20")
  private String s20;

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

  public String getS10() {
    return s10;
  }

  public void setS10(String s10) {
    this.s10 = s10;
  }

  public String getS11() {
    return s11;
  }

  public void setS11(String s11) {
    this.s11 = s11;
  }

  public String getS12() {
    return s12;
  }

  public void setS12(String s12) {
    this.s12 = s12;
  }

  public String getS13() {
    return s13;
  }

  public void setS13(String s13) {
    this.s13 = s13;
  }

  public String getS14() {
    return s14;
  }

  public void setS14(String s14) {
    this.s14 = s14;
  }

  public String getS15() {
    return s15;
  }

  public void setS15(String s15) {
    this.s15 = s15;
  }

  public String getS16() {
    return s16;
  }

  public void setS16(String s16) {
    this.s16 = s16;
  }

  public String getS17() {
    return s17;
  }

  public void setS17(String s17) {
    this.s17 = s17;
  }

  public String getS18() {
    return s18;
  }

  public void setS18(String s18) {
    this.s18 = s18;
  }

  public String getS19() {
    return s19;
  }

  public void setS19(String s19) {
    this.s19 = s19;
  }

  public String getS20() {
    return s20;
  }

  public void setS20(String s20) {
    this.s20 = s20;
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

