// 工具类包
package com.cursor.uavmanager.util;

import java.util.Random;

/**
 * 「AI 自动生成属性」工具（演示用）。
 * 当用户新增/编辑时没填型号、品牌、状态，Service 会调用这里随机选一个默认值。
 * 并不是真的调用 AI 接口，只是从预设数组里 random。
 */
public final class AiAttributeGenerator {

    /** 预设型号列表 */
    private static final String[] MODELS = {"Mavic-3", "Phantom-4", "Inspire-2", "Anafi", "EVO-II", "Skydio-2"};
    /** 预设品牌列表 */
    private static final String[] BRANDS = {"DJI", "Parrot", "Autel", "Skydio", "Yuneec"};
    /** 预设状态列表 */
    private static final String[] STATUS = {"空闲", "任务中", "维护中", "停用"};

    private static final Random RND = new Random();

    /** 私有构造：工具类不允许 new 实例 */
    private AiAttributeGenerator() {
    }

    /** 随机返回一个型号 */
    public static String genModel() {
        return MODELS[RND.nextInt(MODELS.length)];
    }

    /** 随机返回一个品牌 */
    public static String genBrand() {
        return BRANDS[RND.nextInt(BRANDS.length)];
    }

    /** 随机返回一个状态 */
    public static String genStatus() {
        return STATUS[RND.nextInt(STATUS.length)];
    }
}
