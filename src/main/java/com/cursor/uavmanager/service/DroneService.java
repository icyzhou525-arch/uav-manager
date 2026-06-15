// 业务服务接口包：定义无人机相关业务「能做什么」，不写具体实现
package com.cursor.uavmanager.service;

// 无人机实体
import com.cursor.uavmanager.domain.Drone;

// 列表查询返回多条记录
import java.util.List;

/**
 * 无人机业务服务接口。
 * Controller 只依赖这个接口；真正逻辑在 DroneServiceImpl 里。
 */
public interface DroneService {

    /** 新增一条无人机 */
    Drone create(Drone drone);

    /** 修改一条无人机（drone 里必须带 id） */
    Drone update(Drone drone);

    /** 按主键删除 */
    void deleteById(Long id);

    /** 按主键查询单条，不存在返回 null */
    Drone getById(Long id);

    /**
     * 列表查询：q 为空查全部；有值则模糊搜索名称/型号/品牌/状态
     *
     * @param q 搜索关键字，可为 null 或空字符串
     */
    List<Drone> list(String q);
}
