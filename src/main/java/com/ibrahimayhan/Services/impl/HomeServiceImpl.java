package com.ibrahimayhan.Services.impl;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ibrahimayhan.Services.IHomeService;
import com.ibrahimayhan.dto.DtoHome;
import com.ibrahimayhan.dto.DtoRoom;
import com.ibrahimayhan.entites.Home;
import com.ibrahimayhan.entites.Room;
import com.ibrahimayhan.repository.HomeRepository;

@Service
public class HomeServiceImpl implements IHomeService {

	@Autowired
	private HomeRepository homeRepository;
	
	@Override
	public DtoHome findHomeById(Long id) {

		Optional<Home> optional= homeRepository.findById(id);
		if(optional.isEmpty())
			return null;
		Home home=optional.get();
		DtoHome dtoHome=new DtoHome();
		BeanUtils.copyProperties(home, dtoHome);
		List<Room> dbRooms=home.getRoom();
		for (Room room : dbRooms) {
			DtoRoom dtoRoom=new DtoRoom();
			BeanUtils.copyProperties(room, dtoRoom);
			dtoHome.getRooms().add(dtoRoom);//önce evin odalarının nesnesini  getirip sonra odaları tek tek dolduruyorum for yardımıyla
		}
		
		return dtoHome;
	}

	
}
