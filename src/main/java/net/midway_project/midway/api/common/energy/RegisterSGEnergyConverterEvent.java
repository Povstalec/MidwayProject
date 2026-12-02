package net.midway_project.midway.api.common.energy;

import net.midway_project.midway.api.common.misc.InstanceSearchTree;
import net.neoforged.bus.api.Event;
import net.neoforged.fml.event.IModBusEvent;
import net.neoforged.neoforge.energy.IEnergyStorage;

public class RegisterSGEnergyConverterEvent extends Event implements IModBusEvent
{
	private final InstanceSearchTree<SGEnergyConverter> tree;
	
	RegisterSGEnergyConverterEvent(InstanceSearchTree<SGEnergyConverter> tree)
	{
		this.tree = tree;
	}
	
	public boolean registerSGEnergyConverter(Class<? extends IEnergyStorage> clazz, SGEnergyConverter energyStorageHelper)
	{
		return this.tree.put(clazz, energyStorageHelper);
	}
}
