package com.nirakar.creational.singleton.complaint;

public class SingletonEagerInitalization {
	// Eager initialization
	private static SingletonEagerInitalization INSTANCE;

	static {
		try {
			INSTANCE = new SingletonEagerInitalization();
		} catch (Exception e) {
			System.out.println("Error caught ");
		}
	}

	private SingletonEagerInitalization() {
	}

	public static SingletonEagerInitalization getInstance() {
		return INSTANCE;
	}
	public static void main(String[] args) {
		System.out.println(" *** "+SingletonEagerInitalization.INSTANCE);
	}
}
