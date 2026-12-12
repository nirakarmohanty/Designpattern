package com.nirakar.creational.singleton.complaint;

public class SingletonMisclaneous {

	private static final SingletonMisclaneous INSTANCE=new SingletonMisclaneous();

	private SingletonMisclaneous() {
	}

	public static SingletonMisclaneous getInstance() {
		return INSTANCE;
	}
}
