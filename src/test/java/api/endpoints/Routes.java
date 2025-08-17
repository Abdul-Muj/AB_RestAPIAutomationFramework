package api.endpoints;

public class Routes {
	
	/*
	 * Create user POST https://petstore.swagger.io/v2/
	 * GET user GET https://petstore.swagger.io/v2/user/{username}
	 * update user UPDATE https://petstore.swagger.io/v2/user/{username}
	 * delete user DELETE https://petstore.swagger.io/v2/user/{username}
	 */
	
	public static String base_url = "https://petstore.swagger.io/v2";
	
	//User module end point urls
	
	public static String post_url = base_url + "/user";
	public static String get_url = base_url + "/user/{username}";
	public static String update_url = base_url + "/user/{username}";
	public static String delete_url = base_url + "/user/{username}";
	
	//Pet module end point URL'S
	
	// Store module end point URL'S
	
}
