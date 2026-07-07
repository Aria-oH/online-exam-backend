package com.fzl.oe.vo;

import com.fzl.oe.entity.FillQuestion;
import com.fzl.oe.entity.JudgeQuestion;
import com.fzl.oe.entity.MultiQuestion;
import lombok.Data;

/**
 * 题目 接口返回对象
 *
 * @author: ShanZhu
 * @date: 2023-11-20
 */
@Data
public class QuestionVO {

    /**
     * 题目类型
     */
    private String type;

    /**
     * 填空题
     */
    private FillQuestion fillQuestion;

    /**
     * 判断题
     */
    private JudgeQuestion judgeQuestion;

    /**
     * 选择题
     */
    private MultiQuestion multiQuestion;

}
