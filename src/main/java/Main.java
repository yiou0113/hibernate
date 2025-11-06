
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.Department;
import com.example.Employee;
import com.example.HibernateUtil;

public class Main {
	public static void main(String[] args) {
		Session session = HibernateUtil.getSessionFactory().openSession();

		try {
			// 1️⃣ 新增資料
			Transaction transaction = session.beginTransaction();

			Department department = new Department();
			department.setDepartment("IT");

			Employee employee = new Employee();
			employee.setName("John Doe");
			employee.setDepartment(department); // 關聯設定
			department.getEmployees().add(employee); // 雙向關聯

			session.save(department); // cascade = ALL → 會自動存 employee
			transaction.commit();

			// 2️⃣ 查詢資料
			Employee emp = session.get(Employee.class, 1);
			Department dep = session.get(Department.class, 1);
			System.out.println("✅ Employee Name: " + emp.getName());
			System.out.println("✅ Department: " + dep.getDepartment());

			// 3️⃣ 更新資料
			transaction = session.beginTransaction();
			dep.setDepartment("HR");
			session.update(dep);
			transaction.commit();

			// 4️⃣ 刪除資料
			transaction = session.beginTransaction();
			session.delete(dep); // cascade = ALL → employee 也會刪掉
			transaction.commit();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.close();
			HibernateUtil.shutdown();
		}

	}
}
