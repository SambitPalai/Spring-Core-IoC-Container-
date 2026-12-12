package com.valueInjectionCodes;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SetterValueInjection {
	private String character;
	private int damage;
	
	@Value("player")
	public void setCharacter(String character) {
		this.character = character;
	}
	
	@Value("100")
	public void setDamage(int damage) {
		this.damage = damage;
	}

	@Override
	public String toString() {
		return "SetterValueInjection [character=" + character + ", damage=" + damage + "]";
	}
	
}
