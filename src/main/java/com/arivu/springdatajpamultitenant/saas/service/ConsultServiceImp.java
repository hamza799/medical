package com.arivu.springdatajpamultitenant.saas.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.arivu.springdatajpamultitenant.saas.model.consultation_synthese;
import com.arivu.springdatajpamultitenant.saas.repository.ConsultJpaRepository;
import com.arivu.springdatajpamultitenant.saas.repository.DossierMedicalJpaRepository;
import com.arivu.springdatajpamultitenant.saas.repository.PatientRepository;
import com.arivu.springdatajpamultitenant.saas.web.dto.ConsultationSyntheseDto;




@Service
public class ConsultServiceImp  implements ConsultService{

	

	@Autowired
    private ConsultJpaRepository consultJpaRepository;
	
	@Autowired
    private PatientRepository patientRepository;

	@Autowired
    private PatientService patientService;
	
	
	@Autowired
	private DossierMedicalJpaRepository dossierMedicalJpaRepository;
	
	public void ConsultSyntheAdd(ConsultationSyntheseDto ConsultSynthDto)
	{
		
		consultation_synthese consultadd = new consultation_synthese();
		
		System.out.print("okey date : "+ConsultSynthDto.getNamepatient());
		
		consultadd.setPatient(patientRepository.findpatientById(ConsultSynthDto.getNamepatient()));
		System.out.print("okey date555 : "+consultadd.getPatient().getIdonglet());
		consultadd.setstate_of_delete(0);
		
		consultadd.setSigne_generaux_cardio(ConsultSynthDto.getSigne_generaux_cardio());
		
	    consultadd.setAutre(ConsultSynthDto.getAutre());
		
		consultadd.setReveue_system_abdomen(ConsultSynthDto.getReveue_system_abdomen());
		
		consultadd.setReveue_system_aire_ganglionnaire(ConsultSynthDto.getReveue_system_aire_ganglionnaire());
		
		consultadd.setReveue_system_cutaneo_muqueux(ConsultSynthDto.getReveue_system_cutaneo_muqueux());
		consultadd.setReveue_system_endocrinologique(ConsultSynthDto.getReveue_system_endocrinologique());
		
		consultadd.setReveue_system_gynecologique(ConsultSynthDto.getReveue_system_gynecologique());
		consultadd.setReveue_system_mental(ConsultSynthDto.getReveue_system_mental());
		
		consultadd.setReveue_system_neurologique(ConsultSynthDto.getReveue_system_neurologique());
		consultadd.setReveue_system_ophttalmologique(ConsultSynthDto.getReveue_system_ophttalmologique());

		consultadd.setReveue_system_ortohinolarynge_stomalogique(ConsultSynthDto.getReveue_system_ortohinolarynge_stomalogique());
		consultadd.setReveue_system_osteoarticulaire(ConsultSynthDto.getReveue_system_osteoarticulaire());

		consultadd.setReveue_system_pulmonaire(ConsultSynthDto.getReveue_system_pulmonaire());
		consultadd.setReveue_system_uronephrologique(ConsultSynthDto.getReveue_system_uronephrologique());
		
		consultadd.setSigne_generaux_mesure(ConsultSynthDto.getSigne_generaux_mesure());
		consultadd.setSigne_generaux_observation(ConsultSynthDto.getSigne_generaux_observation());
		
		
		consultadd.setDescription(ConsultSynthDto.getDescription());
		consultadd.setDateconsult(ConsultSynthDto.getDateconsult());
		//consultadd.setIdconsult( consultadd.getPatient().getIdonglet().intValue());
		
		
		consultJpaRepository.save(consultadd);
	}
	
	   public void deleteSynt(long idp)
	    {
		   consultJpaRepository.DeleteupdateMaquetteState(idp);
	    }
	   
	   
	   public consultation_synthese findByIdSynt(long idpsyn)
	   {
		   return consultJpaRepository.findOne(idpsyn);
	   }
	    
}
