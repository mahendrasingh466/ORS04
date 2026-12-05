import java.sql.Timestamp;

import in.co.rays.proj04.bean.RoleBean;
import in.co.rays.proj04.model.RoleModel;

public class RoleTest {
	
			
		
//		  private static void add() {
//
//		        RoleBean roleBean = new RoleBean();
//
//		        roleBean.setName("Admin");
//		        roleBean.setDescription("Administrator Role");
//
//		        roleBean.setCreatedBy("root");
//		        roleBean.setModifiedBy("root");
//
//		        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
//
//		        roleBean.setCreatedDatetime(timestamp);
//		        roleBean.setModifiedDatetime(timestamp);
//
//		        RoleModel model = new RoleModel();
//
//		        long pk = model.add(roleBean);
//
//		        System.out.println("Role added successfully");
//		        System.out.println("Role ID = " + pk);
//		    
//		
//		
//		
//	}
//		  
		  
		 private static void testfindByName() {
		        RoleBean roleBean = new RoleBean();
 
		        roleBean.setName("Admin");
		        
		        RoleModel model = new RoleModel();
		        RoleBean byName = model.findByName(roleBean.getName());
		        System.out.println("Role Name is "+byName.getName());
		 }
		  
		  
		  
		  public static void main(String[] args) throws Exception {
//		        add();
		        testfindByName();
		    }

}
