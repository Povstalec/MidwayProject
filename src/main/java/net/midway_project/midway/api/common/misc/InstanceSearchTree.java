package net.midway_project.midway.api.common.misc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InstanceSearchTree<V>
{
	private final Map<Class<?>, V> map = new HashMap<>(); // Map for faster access
	
	private final List<Node> root = new ArrayList<>();
	private final V defaultValue;
	
	public InstanceSearchTree(V defaultValue)
	{
		this.defaultValue = defaultValue;
	}
	
	public boolean put(Class<?> key, V value)
	{
		for(int i = 0; i < root.size(); ++i)
		{
			if(root.get(i).key == key)
				return false; // Already contains this key
			
			// Found a new instance of the child
			if(root.get(i).key.isAssignableFrom(key))
				return root.get(i).tryAddChild(key, value);
			// Child key is an instance of the key
			else if(key.isAssignableFrom(root.get(i).key))
			{
				Node childNode = root.get(i);
				Node node = new Node(key, value);
				node.children.add(childNode);
				
				root.set(i, node);
				map.put(key, value);
				return true;
			}
		}
		
		// No class like this has been found, add it to the root
		root.add(new Node(key, value));
		map.put(key, value);
		
		return true;
	}
	
	private V computeAbsent(Class<?> key)
	{
		for(int i = 0; i < root.size(); ++i)
		{
			// Found a new instance of the child
			if(root.get(i).key.isAssignableFrom(key))
				return root.get(i).computeAbsent(key);
			// Child key is an instance of the key
			else if(key.isAssignableFrom(root.get(i).key))
			{
				Node childNode = root.get(i);
				Node node = new Node(key, defaultValue);
				node.children.add(childNode);
				
				root.set(i, node);
				return defaultValue;
			}
		}
		
		// No class like this has been found, add it as a child
		root.add(new Node(key, defaultValue));
		return defaultValue;
	}
	
	public V get(Class<?> key)
	{
		return map.computeIfAbsent(key, this::computeAbsent);
	}
	
	public boolean containsKey(Class<?> key)
	{
		return map.containsKey(key);
	}
	
	private class Node
	{
		private final Class<?> key;
		private final V value;
		
		private List<Node> children = new ArrayList<>(1);
		
		public Node(Class<?> key, V value)
		{
			this.key = key;
			this.value = value;
		}
		
		private boolean tryAddChild(Class<?> key, V value)
		{
			for(int i = 0; i < children.size(); ++i)
			{
				if(children.get(i).key == key)
					return false; // Already contains this key
				
				// Found a new instance of the child
				if(children.get(i).key.isAssignableFrom(key))
					return children.get(i).tryAddChild(key, value);
				// Child key is an instance of the key
				else if(key.isAssignableFrom(children.get(i).key))
				{
					Node childNode = children.get(i);
					Node node = new Node(key, value);
					node.children.add(childNode);
					
					children.set(i, node);
					map.put(key, value);
					return true;
				}
			}
			
			// No class like this has been found, add it as a child
			children.add(new Node(key, value));
			map.put(key, value);
			return true;
		}
		
		private V computeAbsent(Class<?> key)
		{
			for(int i = 0; i < children.size(); ++i)
			{
				// Found a new instance of the child
				if(children.get(i).key.isAssignableFrom(key))
					return children.get(i).computeAbsent(key);
				// Child key is an instance of the key
				else if(key.isAssignableFrom(children.get(i).key))
				{
					Node childNode = children.get(i);
					Node node = new Node(key, value);
					node.children.add(childNode);
					
					children.set(i, node);
					return value;
				}
			}
			
			// No class like this has been found, add it as a child
			children.add(new Node(key, value));
			return value;
		}
	}
}
