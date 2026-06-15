// 实体类（domain）包：描述业务里「无人机」一条记录长什么样
package com.cursor.uavmanager.domain;

// Lombok：自动生成 getter/setter、toString 等
import lombok.Data;

// 校验注解：名称不能为空
import javax.validation.constraints.NotBlank;
// 校验注解：字符串最大长度
import javax.validation.constraints.Size;

// Java 日期类型，对应数据库 created_at / updated_at
import java.util.Date;

/**
 * 无人机实体类，与数据库表 uav_drone 的字段对应。
 * 既用于 MyBatis 查询结果映射，也用于表单提交绑定（ModelAttribute 注解）。
 */
@Data // Lombok：生成 getName/setName 等方法，不用手写
public class Drone {

    /** 主键 ID，数据库自增 */
    private Long id;

    /** 无人机名称，必填 */
    @NotBlank(message = "名称不能为空")
    @Size(max = 100, message = "名称最长 100 字符")
    private String name;

    /** 型号，可为空（空时 Service 会用 AI 工具随机生成） */
    @Size(max = 100, message = "型号最长 100 字符")
    private String model;

    /** 品牌，可为空 */
    @Size(max = 100, message = "品牌最长 100 字符")
    private String brand;

    /** 状态，如：空闲、任务中 */
    @Size(max = 50, message = "状态最长 50 字符")
    private String status;

    /** 创建时间，新增时由 Service 设置 */
    private Date createdAt;

    /** 最后更新时间，新增/修改时由 Service 设置 */
    private Date updatedAt;
}
