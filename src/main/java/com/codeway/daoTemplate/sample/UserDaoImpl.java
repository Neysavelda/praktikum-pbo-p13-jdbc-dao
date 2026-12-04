package com.codeway.daoTemplate.sample;

import com.codeway.daoTemplate.dao.GenericDaoImpl;
//import com.codeway.daoTemplate.utils.TemplateLogger;
//import com.codeway.daoTemplate.utils.PooledDataSource;

public class UserDaoImpl extends GenericDaoImpl<Integer, User> {

	public UserDaoImpl() {
		super(User.class, new MyDataSource());

//		super(User.class, PooledDataSource.getInstance());
//		TemplateLogger.shouldLog =false;
	}
	
	public User getUserByMobileNo(String mobile) throws Exception {
		 return getSingleEntity("mobile=?", mobile);
	}

//	public List<User> searchUsersByName(String name) throws Exception {
//		return getList("name like ?", "%"+name+"%");
//	}
//	private static UserDaoImpl instance;
//	
//	public static UserDaoImpl getInstance() {
//		if(instance ==null){
//			synchronized (UserDaoImpl.class) {
//	            if(instance == null){
//	                instance = new UserDaoImpl();
//	            }
//	        }
//		}
//		return instance;
//	}
	
	public static void main(String[] args) throws Exception {

		UserDaoImpl userDao = new UserDaoImpl();

		// Bersihkan sisa data dari eksekusi sebelumnya (hapus berdasarkan kondisi)
		userDao.remove("mobile = ?", "999999998");

		// 1. CREATE: simpan user baru
		User user = new User();
		user.setEmail("test@abc1.com");
		user.setName("user 2 ");
		user.setMobile("999999998");

		userDao.save(user);
		System.out.println("[CREATE] user tersimpan dengan id = " + user.getId());

		// 2. READ: ambil user berdasarkan nomor HP
		User existing = userDao.getUserByMobileNo("999999998");
		System.out.println("[READ] nama = " + existing.getName()
				+ ", email = " + existing.getEmail());

		// 3. UPDATE: ubah data, lalu simpan perubahannya
		existing.setName("user 2 (diubah)");
		existing.setEmail("update@abc1.com");
		userDao.update(existing);

		User afterUpdate = userDao.get(existing.getId());
		System.out.println("[UPDATE] nama = " + afterUpdate.getName()
				+ ", email = " + afterUpdate.getEmail());

		// 4. DELETE: hapus user berdasarkan id
		userDao.remove(existing.getId());

		User afterDelete = userDao.get(existing.getId());
		System.out.println("[DELETE] data setelah dihapus = " + afterDelete);
	}
}
