package net.midway_project.midway.api.common.energy;

import net.midway_project.midway.api.common.misc.InstanceSearchTree;
import net.neoforged.fml.ModLoader;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.jetbrains.annotations.Nullable;

public class SGEnergyHelper
{
	private static final InstanceSearchTree<SGEnergyConverter> CONVERTERS =
			new InstanceSearchTree<>(IntSGEnergyConverter.INSTANCE); // Map with all the predefined values
	
	/**
	 * Transforms the provided long energy to int energy accepted by ordinary {@link IEnergyStorage}
	 * @param energy Energy in long
	 * @return Energy in int, capped by the integer max value
	 */
	public static int regularEnergy(long energy)
	{
		return (int) Math.min(Integer.MAX_VALUE, energy);
	}
	
	//============================================================================================
	//******************************************Register******************************************
	//============================================================================================
	
	public static void register()
	{
		ModLoader.postEventWrapContainerInModOrder(new RegisterSGEnergyConverterEvent(CONVERTERS));
	}
	
	//============================================================================================
	//**************************************Energy functions**************************************
	//============================================================================================
	
	public static long receiveEnergy(@Nullable IEnergyStorage energyStorage, long maxReceive, boolean simulate)
	{
		if(energyStorage == null)
			return 0;
		
		return CONVERTERS.get(energyStorage.getClass()).receiveEnergy(energyStorage, maxReceive, simulate);
	}
	
	public static long extractEnergy(@Nullable IEnergyStorage energyStorage, long maxExtract, boolean simulate)
	{
		if(energyStorage == null)
			return 0;
		
		return CONVERTERS.get(energyStorage.getClass()).extractEnergy(energyStorage, maxExtract, simulate);
	}
	
	public static long getEnergyStored(@Nullable IEnergyStorage energyStorage)
	{
		if(energyStorage == null)
			return 0;
		
		return CONVERTERS.get(energyStorage.getClass()).getEnergyStored(energyStorage);
	}
	
	public static long getEnergyCapacity(@Nullable IEnergyStorage energyStorage)
	{
		if(energyStorage == null)
			return 0;
		
		return CONVERTERS.get(energyStorage.getClass()).getEnergyCapacity(energyStorage);
	}
}
