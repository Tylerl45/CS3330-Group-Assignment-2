package edu.cs3330.campusquest;

import java.util.Objects;

public class Student {
	private String name;
	private int points;

	public Student(String name) {
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException();
		}

		this.name = name;
		this.points = 0;
	}

	public void addPoints(int amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException();
		}

		points += amount;
	}

	public String getName() {
		return name;
	}

	public int getPoints() {
		return points;
	}

	@Override
	public int hashCode() {
		return Objects.hash(name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (!(obj instanceof Student)) return false;
		Student other = (Student) obj;
		return Objects.equals(name, other.name);
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", points=" + points + "]";
	}
}
