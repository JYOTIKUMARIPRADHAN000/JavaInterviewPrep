package com.practice.collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

public class Driver {

	public static void main(String[] args) {
		// Map<Employee, Integer> empList = new HashMap<>();

		Map<Employee, Integer> empList = new ConcurrentHashMap<>();

		empList.put(new Employee("hari", 788), 1);
		empList.put(new Employee("miri", 228), 2);
		empList.put(new Employee("sari", 188), 3);
		empList.put(new Employee("runi", 588), 4);
		empList.put(new Employee("juni", 988), 5);

		Iterator<Entry<Employee, Integer>> itr = empList.entrySet().iterator();

		while (itr.hasNext()) {
			Entry<Employee, Integer> num = itr.next();
			System.out.println(num.getKey().getName() + num.getValue());
			empList.put(new Employee("minu", 7788), 6);

		}

	}

}
