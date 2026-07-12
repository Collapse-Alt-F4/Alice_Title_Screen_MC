package com.example.examplemod.ui;

/**
 * 标题界面按钮行为枚举
 *
 * ButtonRenderer 只负责告诉 AliceTitleScreen：
 * “用户按下了哪个按钮。”
 *
 * 真正执行 Screen 切换由 AliceTitleScreen 完成。
 */
public enum MenuAction {

    /**
     * 开始游戏（单人世界）
     */
    SINGLEPLAYER,

    /**
     * 继续游戏（多人服务器）
     */
    MULTIPLAYER,

    /**
     * 设置
     */
    OPTIONS,

    /**
     * Mods（以后放角落按钮）
     */
    MODS,

    /**
     * 退出游戏
     */
    QUIT

}