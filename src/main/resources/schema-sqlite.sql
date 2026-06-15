-- SQLite 建表脚本：表名 uav_drone

CREATE TABLE IF NOT EXISTS uav_drone (
  id INTEGER PRIMARY KEY AUTOINCREMENT,  -- 主键自增
  name TEXT NOT NULL,                    -- 名称，必填
  model TEXT,                            -- 型号
  brand TEXT,                            -- 品牌
  status TEXT,                           -- 状态
  created_at DATETIME NOT NULL,          -- 创建时间
  updated_at DATETIME NOT NULL           -- 更新时间
);
