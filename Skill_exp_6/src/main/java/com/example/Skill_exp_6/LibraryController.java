package com.example.Skill_exp_6;
import java.util.*;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LibraryController {
	
@GetMapping("/welcome")	
public String show()
{
	return "Welcome to Spriong Boot";
}
@GetMapping("/count")
public int tot()
{
	return 100;
}
@GetMapping("/price")
public double pr()
{
	return 199.9;
}

String booknames[] = {"java","React","JavaScript"};
@GetMapping("/books")
public List<String> booktitles()
{
  return Arrays.asList(booknames); 
}
@GetMapping("/books/{id}")
public String bookdetails(@PathVariable int id)
{
	return "The book details are"+id;
}
@GetMapping("/search")
public String display(@RequestParam String title)
{
	return "the title is"+title;
}
@GetMapping("/author/{name}")
public String Auth(@PathVariable String name)
{
	return "the name is "+name;
}
List<Book> booklist=new ArrayList<>();
@PostMapping("/addbook")
public void addBook(@RequestBody Book b )
{
	booklist.add(b);
}

@GetMapping("/viewbooks")
public List<Book> showbooks()
{
	return booklist;
}


}
