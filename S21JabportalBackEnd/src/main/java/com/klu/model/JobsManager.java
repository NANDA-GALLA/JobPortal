package com.klu.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.gson.GsonBuilder;
import com.klu.repository.JobsRepository;

@Service
public class JobsManager {
	@Autowired
	  JobsRepository JR;
	  
	  //Create New Jobs
	  public String createJobs(Jobs J)
	  {
	    try 
	    {
	      JR.save(J);
	      return "200::New Job has been created";
	      
	    } 
	    catch (Exception e)
	    {
	      return "404::" + e.getMessage();
	    }
	  }
	  
	  //Read all Jobs
	  public String readJobs()
	  {
	    try 
	    {
	      List<Jobs> jobsList = JR.findAll();
	      return new GsonBuilder().create().toJson(jobsList);
	    } 
	    catch (Exception e) {
	      return "404::" + e.getMessage();
	    }
	  }
	  
	  
	  
	//Get Data by Id
	  public String getDataById(Long id)
	  {
	    try 
	    {
	      Jobs J = JR.findById(id).get();
	      return new GsonBuilder().create().toJson(J);
	    } 
	    catch (Exception e) {
	      return "404::" + e.getMessage();
	    }
	  }
	  
	  //Update Data
	  public String updateJobs(Jobs J)
	  {
	    try 
	    {
	      JR.save(J);
	      return "200::Job has been updated";
	      
	    } 
	    catch (Exception e)
	    {
	      return "404::" + e.getMessage();
	    }
	  }
	  
	  //Delete Jobs
	  public String deleteJobs(Long id)
	  {
	    try {
	      JR.deleteById(id);
	      return "200::Job has been deleted";
	    } catch (Exception e) {
	      return "404::" + e.getMessage();
	    }
	  }
	  
}
