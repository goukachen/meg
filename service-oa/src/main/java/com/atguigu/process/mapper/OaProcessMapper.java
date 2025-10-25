package com.atguigu.process.mapper;


import com.atguigu.model.process.Process;
import com.atguigu.vo.process.ProcessQueryVo;
import com.atguigu.vo.process.ProcessVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 审批类型 Mapper 接口
 * </p>
 *
 * @author atguigu
 * @since 2025-09-12
 */
public interface OaProcessMapper extends BaseMapper<Process> {
    public IPage<ProcessVo> selectPage(IPage<ProcessVo> pageParam, @Param("vo") ProcessQueryVo processQueryVo);
}
