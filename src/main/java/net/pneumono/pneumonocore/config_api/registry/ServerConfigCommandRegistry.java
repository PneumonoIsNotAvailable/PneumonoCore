package net.pneumono.pneumonocore.config_api.registry;

import net.pneumono.pneumonocore.config_api.configurations.AbstractConfiguration;
import net.pneumono.pneumonocore.config_api.ConfigApi;
import net.pneumono.pneumonocore.config_api.ConfigFile;

@SuppressWarnings("unused")
@Deprecated(forRemoval = true)
public class ServerConfigCommandRegistry {
    /**
     * @deprecated This was kind of useless anyway and is now annoying for me to maintain
     */
    @Deprecated(forRemoval = true)
    public static void registerServerConfigCommand(String modId, String commandName) {

    }

    @Deprecated(forRemoval = true)
    public static String getConfigValueString(String modId, String name) {
        ConfigFile modConfigs = ConfigApi.getConfigFile(modId);
        if (modConfigs != null) {
            AbstractConfiguration<?> config = modConfigs.getConfiguration(name);
            if (config != null) {
                return config.info().getModId() + ":" + config.info().getName() + " is set to " + config.getValue().toString();
            }
        }
        return modId + ":" + name + " does not exist!";
    }
}
