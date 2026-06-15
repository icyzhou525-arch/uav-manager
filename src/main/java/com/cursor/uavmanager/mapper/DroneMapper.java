// 持久层（Mapper）包：声明访问数据库的方法，具体 SQL 写在 DroneMapper.xml
package com.cursor.uavmanager.mapper;

import com.cursor.uavmanager.domain.Drone;
// MyBatis：标记这是 Mapper 接口，Spring 会自动创建实现
import org.apache.ibatis.annotations.Mapper;
// MyBatis：给 XML 里的 #{id} 等参数起名
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 无人机表 uav_drone 的 MyBatis Mapper 接口。
 * 方法名必须与 DroneMapper.xml 里 insert/select 等的 id 一致。
 */
@Mapper // 告诉 MyBatis：这是数据库访问接口
public interface DroneMapper {

    /** 插入一条记录，返回受影响行数 */
    int insert(Drone drone);

    /** 按 id 更新记录 */
    int update(Drone drone);

    /** 按 id 删除 */
    int deleteById(@Param("id") Long id);

    /** 按 id 查询单条 */
    Drone selectById(@Param("id") Long id);

    /** 查询全部，按创建时间倒序（最新的在前） */
    List<Drone> selectAllOrderByCreatedAtDesc();

    /**
     * 模糊搜索：likeQ 一般传 "%关键字%"
     * 在 name、model、brand、status 四个字段里匹配
     */
    List<Drone> search(@Param("likeQ") String likeQ);
}
