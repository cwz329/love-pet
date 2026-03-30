package com.project.demo.dao;

import java.util.List;

import com.project.demo.dao.base.BaseMapper;
import com.project.demo.entity.Score;

/**
 * 评分：Mapper接口
 *
 */
public interface ScoreMapper extends BaseMapper<Score>
{
    /**
     * 查询评分：
     *
     * @param scoreId 评分：ID
     * @return 评分：
     */
    Score selectScoreById(Integer scoreId);

    /**
     * 查询评分：列表
     *
     * @param score 评分：
     * @return 评分：集合
     */
    List<Score> selectScoreList(Score score);

    /**
     * 新增评分：
     *
     * @param score 评分：
     * @return 结果
     */
    int insertScore(Score score);

    /**
     * 修改评分：
     *
     * @param score 评分：
     * @return 结果
     */
    int updateScore(Score score);

    /**
     * 删除评分：
     *
     * @param scoreId 评分：ID
     * @return 结果
     */
    int deleteScoreById(Integer scoreId);

    /**
     * 批量删除评分：
     *
     * @param scoreIds 需要删除的数据ID
     * @return 结果
     */
    int deleteScoreByIds(Integer[] scoreIds);
}
