package com.codeying.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;

/** fMRI识别记录实体 */
@TableName("tb_fmri")
public class Fmri implements Serializable {

    @TableId
    private String id;

    @TableField("huanz")
    private String huanz;

    @TableField(exist = false)
    private Patient huanzFrn;

    @TableField("image")
    private String image;

    @TableField("status")
    private String status;

    @TableField("result_label")
    private String resultLabel;

    @TableField("result_score")
    private String resultScore;

    @TableField("result_json")
    private String resultJson;

    @TableField("remark")
    private String remark;

    @TableField("createtime")
    private Date createtime;

    @TableField("finishtime")
    private Date finishtime;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public void setHuanzFrn(Patient huanzFrn) {
        this.huanzFrn = huanzFrn;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getResultLabel() {
        return resultLabel;
    }

    public void setResultLabel(String resultLabel) {
        this.resultLabel = resultLabel;
    }

    public String getResultScore() {
        return resultScore;
    }

    public void setResultScore(String resultScore) {
        this.resultScore = resultScore;
    }

    public String getResultJson() {
        return resultJson;
    }

    public void setResultJson(String resultJson) {
        this.resultJson = resultJson;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Date getCreatetime() {
        return createtime;
    }

    public void setCreatetime(Date createtime) {
        this.createtime = createtime;
    }

    public Date getFinishtime() {
        return finishtime;
    }

    public void setFinishtime(Date finishtime) {
        this.finishtime = finishtime;
    }
}
