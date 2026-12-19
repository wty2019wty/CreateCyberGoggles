package io.github.forgestove.create_cyber_goggles.foundation.config;

/**
 * 兼容层：flexConfig 0.5.0 已内置触发快捷键的持久化与回调机制。
 * <p>
 * 旧版需要手动在客户端首个 tick 补注册布尔/枚举选项的回调，现在框架的
 * {@code TriggerKeybinds.tick} 已自动处理，因此这里保留为不再额外操作，
 * 避免合并时产生编译错误，同时保持分支的文件存在。
 */
public final class ConfigTriggerKeybinds {
	private ConfigTriggerKeybinds() {}

	public static void tick(net.neoforged.neoforge.client.event.ClientTickEvent.Post ignoredEvent) {
		// flexConfig 0.5.0 已自动处理触发快捷键，无需额外逻辑
	}

	public static void register() {
		// 兼容旧调用点，0.5.0 无需手动注册
	}
}
