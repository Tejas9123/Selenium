package ListenerScript;

import static org.testng.Assert.fail;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.crm.UtilityClass.TakeScrinshotWithListner.class)
public class TestSample {

	



		@Test
		public void tc_001() {
			System.out.println("I am tc_001");
		}
		@Test
		public void tc_002() {
			System.out.println("I am tc_002");
			fail();
		}
		@Test(dependsOnMethods = "tc_002")
		public void tc_003() {
			System.out.println("I am tc_003");
		}
	}

