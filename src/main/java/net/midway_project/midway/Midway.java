package net.midway_project.midway;

import com.mojang.logging.LogUtils;
import net.midway_project.midway.api.common.energy.SGEnergyHelper;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

@Mod(Midway.MODID)
public class Midway
{
    public static final String MODID = "midway";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Midway(IEventBus modEventBus, ModContainer modContainer, Dist dist)
    {
		modEventBus.addListener(this::commonSetup);
    }
	
	private void commonSetup(final FMLCommonSetupEvent event)
	{
		event.enqueueWork(() ->
		{
			SGEnergyHelper.register();
		});
	}
}
