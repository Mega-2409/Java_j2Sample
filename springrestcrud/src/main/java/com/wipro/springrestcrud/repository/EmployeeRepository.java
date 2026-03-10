package com.wipro.springrestcrud.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.wipro.springrestcrud.entity.Employee;

@Repository
public interface EmployeeRepository  extends JpaRepository<Employee, Integer> {
	
	
	public Employee  findByEid(int eid);			
	public Employee  findByEname(String ename);
				// select * from Emp_Table where ename =?;
				
				public List<Employee>  findBySalaryGreaterThan(double salary);
				
				// select * from Emp_Table where salary > ?;
				
				// HQL or JPQL
				//@Query("Select  e  from  Employee  e  where  e.salary between  ?1  and ?2")
				
				@Query("Select  e  from  Employee  e  where  e.salary between  :low  and :high")
				public List<Employee>  getAllSortedByRange(double low , double high);
			
				
				@Query("Select SUM(e.salary) from Employee e")
				public  double  getSumOfSal();
				
				// write Native query
				
				
				@Query(value = "select * from Emp_details", nativeQuery = true )
				public List<Employee>  getAllByNative();

}