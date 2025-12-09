package utilities;

import com.github.javafaker.Faker;
import com.github.javafaker.Internet;

public class RandomDataUtitlities {
	Faker faker=new Faker();
	public String randomUserNmae()
	
	{
		return faker.name().username();
	}
  public String randomPassword()
	
	{
		return faker.internet().password();
	}
  public String randomEmail()
	
 	{
 		return faker.internet().emailAddress();
 	}
  public String randomFullname()
	
 	{
 		return faker.name().fullName();
 	}
	

}
