package gay.badstagram.yes_my_resource_pack_is_compatable.client;

import gay.badstagram.yes_my_resource_pack_is_compatable.ModData;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.LoggerFactory;

public class YesMyResourcePackIsCompatableClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        LoggerFactory.getLogger(ModData.modId).info("Be gay, do crime");
    }
}
