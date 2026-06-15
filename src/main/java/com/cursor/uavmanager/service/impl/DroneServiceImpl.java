// 业务实现类包：写真正的业务逻辑
package com.cursor.uavmanager.service.impl;

import com.cursor.uavmanager.domain.Drone;
import com.cursor.uavmanager.mapper.DroneMapper;
import com.cursor.uavmanager.service.DroneService;
// 当型号/品牌/状态为空时，随机生成默认值（模拟 AI）
import com.cursor.uavmanager.util.AiAttributeGenerator;
import org.springframework.stereotype.Service;
// 判断字符串是否有内容
import org.springframework.util.StringUtils;

import java.util.Date;
import java.util.List;

/**
 * 无人机业务实现类。
 * Controller 调 DroneService，Spring 实际注入的是本类。
 */
@Service // 标记为 Spring 管理的业务 Bean
public class DroneServiceImpl implements DroneService {

    // 数据库访问层，构造器注入（final 保证不可变）
    private final DroneMapper droneMapper;

    /** Spring 启动时自动把 DroneMapper 实例传进来 */
    public DroneServiceImpl(DroneMapper droneMapper) {
        this.droneMapper = droneMapper;
    }

    /**
     * 新增无人机
     * 1. 空字段 AI 补全  2. 设时间  3. 插入数据库
     */
    @Override // 实现接口 DroneService 里的 create 方法
    public Drone create(Drone drone) {
        fillAiAttributesIfBlank(drone); // 型号/品牌/状态为空则随机填
        Date now = new Date();
        drone.setCreatedAt(now);
        drone.setUpdatedAt(now);
        droneMapper.insert(drone); // 执行 INSERT，id 会回填到 drone
        return drone;
    }

    /**
     * 修改无人机：先查是否存在，再更新
     */
    @Override
    public Drone update(Drone drone) {
        Drone existing = droneMapper.selectById(drone.getId());
        if (existing == null) {
            return null; // 记录不存在，Controller 会提示
        }
        fillAiAttributesIfBlank(drone);
        drone.setCreatedAt(existing.getCreatedAt()); // 创建时间不变
        drone.setUpdatedAt(new Date());
        droneMapper.update(drone);
        return drone;
    }

    @Override
    public void deleteById(Long id) {
        droneMapper.deleteById(id);
    }

    @Override
    public Drone getById(Long id) {
        return droneMapper.selectById(id);
    }

    /**
     * 列表：无关键字查全部；有关键字则模糊搜索
     */
    @Override
    public List<Drone> list(String q) {
        if (!StringUtils.hasText(q)) {
            // q 为空：查全部，按创建时间倒序
            return droneMapper.selectAllOrderByCreatedAtDesc();
        }
        // 有搜索词：包一层 % 做 LIKE 模糊匹配
        return droneMapper.search("%" + q.trim() + "%");
    }

    /**
     * 私有工具方法：若型号/品牌/状态为空，用 AiAttributeGenerator 随机生成
     */
    private void fillAiAttributesIfBlank(Drone drone) {
        if (!StringUtils.hasText(drone.getModel())) {
            drone.setModel(AiAttributeGenerator.genModel());
        }
        if (!StringUtils.hasText(drone.getBrand())) {
            drone.setBrand(AiAttributeGenerator.genBrand());
        }
        if (!StringUtils.hasText(drone.getStatus())) {
            drone.setStatus(AiAttributeGenerator.genStatus());
        }
    }
}
