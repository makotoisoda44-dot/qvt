/**
 * QVTo(Query/View/Transformation Operational)のCLI(Command Line Interface).
 * References:<br>
 * https://wiki.eclipse.org/QVTOML/Examples/InvokeInJava<br>
 * https://www.eclipse.org/forums/index.php/t/1084409/<br>
 * https://wiki.eclipse.org/EMF/FAQ#How_do_I_use_EMF_in_standalone_applications_.28such_as_an_ordinary_main.29.3F<br>
 * https://github.com/mrcalvin/qvto-cli<br>
 * https://www.eclipse.org/forums/index.php/t/1060450/<br>
 * https://www.eclipse.org/forums/index.php?t=msg&th=1068396/<br>
 * https://www.eclipse.org/forums/index.php/t/1111773/
 * @author Melco
 */

// 外部ライブラリのインポート
import java.io.IOException;
import java.io.File;
import java.io.OutputStreamWriter;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMLResourceFactoryImpl;
import org.eclipse.emfcloud.jackson.resource.JsonResourceFactory;
import org.eclipse.m2m.qvt.oml.BasicModelExtent;
import org.eclipse.m2m.qvt.oml.ExecutionDiagnostic;
import org.eclipse.m2m.qvt.oml.ExecutionContextImpl;
import org.eclipse.m2m.qvt.oml.ModelExtent;
import org.eclipse.m2m.qvt.oml.TransformationExecutor;
import org.eclipse.m2m.qvt.oml.util.WriterLog;
import org.eclipse.papyrus.MARTE.MARTEPackage;
import org.eclipse.papyrus.MARTE.MARTE_Foundations.NFPs.NFPsPackage;
import org.eclipse.papyrus.MARTE.MARTE_Foundations.Time.TimePackage;
import org.eclipse.papyrus.MARTE.MARTE_Foundations.GRM.GRMPackage;
import org.eclipse.papyrus.MARTE.MARTE_Foundations.Alloc.AllocPackage;
import org.eclipse.papyrus.MARTE.MARTE_Foundations.CoreElements.CoreElementsPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.HLAM.HLAMPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.HRM.HRMPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.HRM.HwLogical.HwLogicalPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.HRM.HwLogical.HwComputing.HwComputingPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.HRM.HwLogical.HwCommunication.HwCommunicationPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.HRM.HwLogical.HwTiming.HwTimingPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.HRM.HwLogical.HwDevice.HwDevicePackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.HRM.HwLogical.HwStorage.HwStoragePackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.HRM.HwLogical.HwStorage.HwMemory.HwMemoryPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.HRM.HwLogical.HwStorage.HwStorageManager.HwStorageManagerPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.HRM.HwPhysical.HwPhysicalPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.HRM.HwPhysical.HwLayout.HwLayoutPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.HRM.HwPhysical.HwPower.HwPowerPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.HRM.HwGeneral.HwGeneralPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.SRM.SRMPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.SRM.SW_ResourceCore.SW_ResourceCorePackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.SRM.SW_Concurrency.SW_ConcurrencyPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.SRM.SW_Brokering.SW_BrokeringPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.SRM.SW_Interaction.SW_InteractionPackage;
import org.eclipse.papyrus.MARTE.MARTE_DesignModel.GCM.GCMPackage;
import org.eclipse.papyrus.MARTE.MARTE_AnalysisModel.GQAM.GQAMPackage;
import org.eclipse.papyrus.MARTE.MARTE_AnalysisModel.SAM.SAMPackage;
import org.eclipse.papyrus.MARTE.MARTE_AnalysisModel.PAM.PAMPackage;
import org.eclipse.papyrus.MARTE.MARTE_Annexes.RSM.RSMPackage;
import org.eclipse.papyrus.MARTE.MARTE_Annexes.VSL.VSLPackage;
import org.eclipse.papyrus.MARTE.MARTE_Annexes.VSL.DataTypes.DataTypesPackage;
import org.eclipse.papyrus.MARTE.MARTE_Annexes.VSL.Variables.VariablesPackage;
import org.eclipse.papyrus.MARTE.MARTE_Annexes.VSL.Operators.OperatorsPackage;
import org.eclipse.papyrus.sysml16.activities.ActivitiesPackage;
import org.eclipse.papyrus.sysml16.allocations.AllocationsPackage;
import org.eclipse.papyrus.sysml16.blocks.BlocksPackage;
import org.eclipse.papyrus.sysml16.constraintblocks.ConstraintBlocksPackage;
import org.eclipse.papyrus.sysml16.deprecatedelements.DeprecatedElementsPackage;
import org.eclipse.papyrus.sysml16.modelelements.ModelElementsPackage;
import org.eclipse.papyrus.sysml16.portsandflows.PortsAndFlowsPackage;
import org.eclipse.papyrus.sysml16.requirements.RequirementsPackage;
import org.eclipse.papyrus.sysml16.sysml.SysMLPackage;
import org.eclipse.papyrus.sysml16.util.SysMLResource;
import org.eclipse.rmf.reqif10.ReqIF10Package;
import org.eclipse.rmf.reqif10.serialization.ReqIF10ResourceFactoryImpl;
import org.eclipse.rmf.reqif10.xhtml.XhtmlPackage;
import org.eclipse.uml2.uml.UMLPackage;
import org.eclipse.uml2.uml.UMLPlugin;
import org.eclipse.uml2.uml.internal.resource.UMLResourceFactoryImpl;

// 内製ライブラリのインポート
import alloy.AlloyPackage;
import alloy.util.AlloyResourceFactoryImpl;
import bytecode.BytecodePackage;
import bytecode.util.BytecodeResourceFactoryImpl;
import cprover.CproverPackage;
import cprover.util.CproverResourceFactoryImpl;
import cspm.CspmPackage;
import cspm.util.CspmResourceFactoryImpl;
import mCRL2.MCRL2Package;
import mCRL2.util.MCRL2ResourceFactoryImpl;
import pog.PogPackage;
import Sysml.SysmlPackage;
import Sysml.util.SysmlResourceFactoryImpl;
import usdm.UsdmPackage;

/**
 * QVToのCLI.
 */
public final class QVToCLI{
	/** 入力ファイル. */
	private final List<String> inputs_ = new ArrayList<>();

	/** 変換コード. */
	private final String xform_;

	/** 出力ファイル. */
	private final List<String> outputs_ = new ArrayList<>();

	/** リソース集合. */
	private final ResourceSet resSet_ = new ResourceSetImpl();

	/** Papyrus SysML. */
	private static final String PSYS = SysMLResource.PROFILES_PATHMAP + "SysML.profile.uml#SysML";

	/** Papyrus SysML Activities. */
	private static final String PSYS_ACTIVE = SysMLResource.PROFILES_PATHMAP + "SysML.profile.uml#SysML.package_packagedElement_Activities";

	/** Papyrus SysML Allocations. */
	private static final String PSYS_ALLOC = SysMLResource.PROFILES_PATHMAP + "SysML.profile.uml#SysML.package_packagedElement_Allocations";

	/** Papyrus SysML Blocks. */
	private static final String PSYS_BLOCK = SysMLResource.PROFILES_PATHMAP + "SysML.profile.uml#SysML.package_packagedElement_Blocks";

	/** Papyrus SysML ConstraintBlocks. */
	private static final String PSYS_CONSTR = SysMLResource.PROFILES_PATHMAP + "SysML.profile.uml#SysML.package_packagedElement_ConstraintBlocks";

	/** Papyrus SysML DeprecatedElements. */
	private static final String PSYS_DEPRE = SysMLResource.PROFILES_PATHMAP + "SysML.profile.uml#SysML.package_packagedElement_DeprecatedElements";

	/** Papyrus SysML ModelElements. */
	private static final String PSYS_MODEL = SysMLResource.PROFILES_PATHMAP + "SysML.profile.uml#SysML.package_packagedElement_ModelElements";

	/** Papyrus SysML Ports&Flows. */
	private static final String PSYS_PORTFLOW = SysMLResource.PROFILES_PATHMAP + "SysML.profile.uml#SysML.package_packagedElement_Ports_u0026Flows";

	/** Papyrus SysML Requirements. */
	private static final String PSYS_REQ = SysMLResource.PROFILES_PATHMAP + "SysML.profile.uml#SysML.package_packagedElement_Requirements";

	/** Papyrus MARTE. */
	private static final String PMARTE_MARTE = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_zaC5cAPHEdyeNfbOYuD9pg";

	/** Papyrus MARTE NFPs . */
	private static final String PMARTE_NFPS = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_U_GAoAPMEdyuUt-4qHuVvQ";

	/** Papyrus MARTE Time. */
	private static final String PMARTE_TIME = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_WStkoAPMEdyuUt-4qHuVvQ";

	/** Papyrus MARTE GRM. */
	private static final String PMARTE_GRM = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_XVWGUAPMEdyuUt-4qHuVvQ";

	/** Papyrus MARTE Alloc. */
	private static final String PMARTE_ALLOC = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_ar8OsAPMEdyuUt-4qHuVvQ";

	/** Papyrus MARTE CoreElements. */
	private static final String PMARTE_CORE = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_-wEewECLEd6UTJZnztgOLw";

	/** Papyrus MARTE HLAM. */
	private static final String PMARTE_HLAM = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_yNSZIAPMEdyuUt-4qHuVvQ";

	/** Papyrus MARTE HRM. */
	private static final String PMARTE_HRM = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_2dtsgAPMEdyuUt-4qHuVvQ";

	/** Papyrus MARTE HwLogical. */
	private static final String PMARTE_HWLOGI = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_P80EcBJwEdygQ5HMNSpiZw";

	/** Papyrus MARTE HwComputing. */
	private static final String PMARTE_HWCOMP = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_aMhZsBJwEdygQ5HMNSpiZw";

	/** Papyrus MARTE HwCommunication. */
	private static final String PMARTE_HWCOMM = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_bmL7UBJwEdygQ5HMNSpiZw";

	/** Papyrus MARTE HwTiming. */
	private static final String PMARTE_HWTIME = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_dG2c0BJwEdygQ5HMNSpiZw";

	/** Papyrus MARTE HwDevice. */
	private static final String PMARTE_HWDEV = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_ja8REBJwEdygQ5HMNSpiZw";

	/** Papyrus MARTE HwStorage. */
	private static final String PMARTE_HWSTO = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_ZJjPoEIbEd6dmI2dd6jVFQ";

	/** Papyrus MARTE HwMemory. */
	private static final String PMARTE_HWMEM = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_gHI-ABJwEdygQ5HMNSpiZw";

	/** Papyrus MARTE HwStorageManager. */
	private static final String PMARTE_HWSTOMGR = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_hst0sBJwEdygQ5HMNSpiZw";

	/** Papyrus MARTE HwPhysical. */
	private static final String PMARTE_HWPHYS = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_R7sL8BJwEdygQ5HMNSpiZw";

	/** Papyrus MARTE HwLayout. */
	private static final String PMARTE_HWLAYOUT = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_uAf6gBJwEdygQ5HMNSpiZw";

	/** Papyrus MARTE HwPower. */
	private static final String PMARTE_HWPOWER = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_vrbyUBJwEdygQ5HMNSpiZw";

	/** Papyrus MARTE HwGeneral. */
	private static final String PMARTE_HWGENERAL = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_WGZ44BJwEdygQ5HMNSpiZw";

	/** Papyrus MARTE SRM. */
	private static final String PMARTE_SRM = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_3VS0wAPMEdyuUt-4qHuVvQ";

	/** Papyrus MARTE SwResourceCore. */
	private static final String PMARTE_SWRES = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_-1fcUBJdEdy3Td9UhuLFPg";

	/** Papyrus MARTE SwConcurrency. */
	private static final String PMARTE_SWCONC = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_A_vtYBJeEdy3Td9UhuLFPg";

	/** Papyrus MARTE SwBroker. */
	private static final String PMARTE_SWBROKE = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_Cf874BJeEdy3Td9UhuLFPg";

	/** Papyrus MARTE SwInteraction. */
	private static final String PMARTE_SWINTER = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_EIfnABJeEdy3Td9UhuLFPg";

	/** Papyrus MARTE GCM. */
	private static final String PMARTE_GCM = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_YgAioAPMEdyuUt-4qHuVvQ";

	/** Papyrus MARTE GQAM. */
	private static final String PMARTE_GQAM = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_4bV20APMEdyuUt-4qHuVvQ";

	/** Papyrus MARTE SAM. */
	private static final String PMARTE_SAM = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_5ZCOIAPMEdyuUt-4qHuVvQ";

	/** Papyrus MARTE PAM. */
	private static final String PMARTE_PAM = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_6c2bkAPMEdyuUt-4qHuVvQ";

	/** Papyrus MARTE RSM. */
	private static final String PMARTE_RSM = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_DIIJoAPNEdyuUt-4qHuVvQ";

	/** Papyrus MARTE VSL. */
	private static final String PMARTE_VSL = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_CHiIYA-LEdyNj8xzjk-DoA";

	/** Papyrus MARTE DataTypes. */
	private static final String PMARTE_DATATYPES = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_9FdqwA-MEdyLh7muGbCqMw";

	/** Papyrus MARTE Variables. */
	private static final String PMARTE_VAR = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_9UgzYA-MEdyLh7muGbCqMw";

	/** Papyrus MARTE Operators. */
	private static final String PMARTE_OPER = "pathmap://Papyrus_PROFILES/MARTE.profile.uml#_jg_Z8PfhEd-f4r3MXmUB9g";

	/**
	 * コンストラクタ.
	 * Eclipse上ではEpsilonを用いてレジストリにパッケージを登録すれば、リソースファクトリとURIマップも登録される模様.<br>
	 * コマンドラインでは、パッケージ、リソースファクトリ、URIマップを明示的に登録しなければならない.
	 * @param inputs  入力ファイル(カンマ区切り複数可)
	 * @param xform   変換コード
	 * @param outputs 出力ファイル(カンマ区切り複数可)
	 * @param psys    Papyrus SysMLフォルダ
	 * @param pmarte  Papyrus MARTEフォルダ
	 */
	public QVToCLI(String inputs, String xform, String outputs, String psys, String pmarte){
		super();
		Arrays.stream(inputs.split(",")).forEach(input-> inputs_.add(input));
		xform_ = xform;
		Arrays.stream(outputs.split(",")).forEach(output-> outputs_.add(output));

		// パッケージをローカルレジストリに登録
		// 変換コードで宣言するモデル型(modeltype)を使えるようにする
		EPackage.Registry pkgMap = resSet_.getPackageRegistry();
		pkgMap.put(UMLPackage.eNS_URI,      UMLPackage.eINSTANCE);		// SysML/UML/MARTE
		pkgMap.put(SysMLPackage.eNS_URI,    SysMLPackage.eINSTANCE);	// 〃
		pkgMap.put(MARTEPackage.eNS_URI,    MARTEPackage.eINSTANCE);	// 〃
		pkgMap.put(SysmlPackage.eNS_URI,    SysmlPackage.eINSTANCE);	// SysMLv2
		pkgMap.put(ReqIF10Package.eNS_URI,  ReqIF10Package.eINSTANCE);	// ReqIF
		pkgMap.put(XhtmlPackage.eNS_URI,    XhtmlPackage.eINSTANCE);	// 〃
		pkgMap.put(UsdmPackage.eNS_URI,     UsdmPackage.eINSTANCE);		// USDM
		pkgMap.put(AlloyPackage.eNS_URI,    AlloyPackage.eINSTANCE);	// Alloy
		pkgMap.put(CspmPackage.eNS_URI,     CspmPackage.eINSTANCE);		// CSPM
		pkgMap.put(MCRL2Package.eNS_URI,    MCRL2Package.eINSTANCE);	// mCRL2
		pkgMap.put(CproverPackage.eNS_URI,  CproverPackage.eINSTANCE);	// CProver
		pkgMap.put(BytecodePackage.eNS_URI, BytecodePackage.eINSTANCE);	// Bytecode
		pkgMap.put(PogPackage.eNS_URI,      PogPackage.eINSTANCE);		// POG(Paired Operation Graph)

		// リソースファクトリをローカルレジストリに登録
		// 入力／出力ファイルの拡張子に対応したXMLパーサを指定
		Map<String, Object> faMap = resSet_.getResourceFactoryRegistry().getExtensionToFactoryMap();
		faMap.put("xml",      new XMLResourceFactoryImpl());		// XML(汎用)
		faMap.put("uml",      new UMLResourceFactoryImpl());		// SysML/UML/MARTE
		faMap.put("sysmlast", new SysmlResourceFactoryImpl());		// SysMLv2
		faMap.put("reqif",    new ReqIF10ResourceFactoryImpl());	// ReqIF
		faMap.put("usdm",     new XMLResourceFactoryImpl());		// USDM
		faMap.put("alsast",   new AlloyResourceFactoryImpl());		// Alloy
		faMap.put("cspast",   new CspmResourceFactoryImpl());		// CSPM
		faMap.put("mcrl2ast", new MCRL2ResourceFactoryImpl());		// mCRL2
		faMap.put("cprover",  new CproverResourceFactoryImpl());	// CProver
		faMap.put("bytec",    new BytecodeResourceFactoryImpl());	// Bytecode

		// URIマップをローカルレジストリに登録
		// 標準プロファイル以外のUMLプロファイルの物理的な位置
		Map<URI, URI> uriMap   = resSet_.getURIConverter().getURIMap();
		URI           sysmlURI = URI.createFileURI(new File(psys).getAbsolutePath());
		URI           marteURI = URI.createFileURI(new File(pmarte).getAbsolutePath());
		uriMap.put(URI.createURI(SysMLResource.LIBRARIES_PATHMAP), sysmlURI.appendSegment("resources").appendSegment("library").appendSegment(""));
		uriMap.put(URI.createURI(SysMLResource.PROFILES_PATHMAP),  sysmlURI.appendSegment("resources").appendSegment("profile").appendSegment(""));
		uriMap.put(URI.createURI("pathmap://Papyrus_PROFILES/"),   marteURI.appendSegment("resources").appendSegment(""));

		// プロファイルマップをローカルレジストリに登録
		// 標準プロファイル以外のUMLプロファイルのURI
		Map<String, URI> prMap = UMLPlugin.getEPackageNsURIToProfileLocationMap();
		// SysML
		prMap.put(ActivitiesPackage.eNS_URI,         URI.createURI(PSYS_ACTIVE));
		prMap.put(AllocationsPackage.eNS_URI,        URI.createURI(PSYS_ALLOC));
		prMap.put(BlocksPackage.eNS_URI,             URI.createURI(PSYS_BLOCK));
		prMap.put(ConstraintBlocksPackage.eNS_URI,   URI.createURI(PSYS_CONSTR));
		prMap.put(DeprecatedElementsPackage.eNS_URI, URI.createURI(PSYS_DEPRE));
		prMap.put(ModelElementsPackage.eNS_URI,      URI.createURI(PSYS_MODEL));
		prMap.put(PortsAndFlowsPackage.eNS_URI,      URI.createURI(PSYS_PORTFLOW));
		prMap.put(RequirementsPackage.eNS_URI,       URI.createURI(PSYS_REQ));
		// MARTE
		prMap.put(MARTEPackage.eNS_URI,            URI.createURI(PMARTE_MARTE));
		prMap.put(NFPsPackage.eNS_URI,             URI.createURI(PMARTE_NFPS));
		prMap.put(TimePackage.eNS_URI,             URI.createURI(PMARTE_TIME));
		prMap.put(GRMPackage.eNS_URI,              URI.createURI(PMARTE_GRM));
		prMap.put(AllocPackage.eNS_URI,            URI.createURI(PMARTE_ALLOC));
		prMap.put(CoreElementsPackage.eNS_URI,     URI.createURI(PMARTE_CORE));
		prMap.put(HLAMPackage.eNS_URI,             URI.createURI(PMARTE_HLAM));
		prMap.put(HRMPackage.eNS_URI,              URI.createURI(PMARTE_HRM));
		prMap.put(HwLogicalPackage.eNS_URI,        URI.createURI(PMARTE_HWLOGI));
		prMap.put(HwComputingPackage.eNS_URI,      URI.createURI(PMARTE_HWCOMP));
		prMap.put(HwCommunicationPackage.eNS_URI,  URI.createURI(PMARTE_HWCOMM));
		prMap.put(HwTimingPackage.eNS_URI,         URI.createURI(PMARTE_HWTIME));
		prMap.put(HwDevicePackage.eNS_URI,         URI.createURI(PMARTE_HWDEV));
		prMap.put(HwStoragePackage.eNS_URI,        URI.createURI(PMARTE_HWSTO));
		prMap.put(HwMemoryPackage.eNS_URI,         URI.createURI(PMARTE_HWMEM));
		prMap.put(HwStorageManagerPackage.eNS_URI, URI.createURI(PMARTE_HWSTOMGR));
		prMap.put(HwPhysicalPackage.eNS_URI,       URI.createURI(PMARTE_HWPHYS));
		prMap.put(HwLayoutPackage.eNS_URI,         URI.createURI(PMARTE_HWLAYOUT));
		prMap.put(HwPowerPackage.eNS_URI,          URI.createURI(PMARTE_HWPOWER));
		prMap.put(HwGeneralPackage.eNS_URI,        URI.createURI(PMARTE_HWGENERAL));
		prMap.put(SRMPackage.eNS_URI,              URI.createURI(PMARTE_SRM));
		prMap.put(SW_ResourceCorePackage.eNS_URI,  URI.createURI(PMARTE_SWRES));
		prMap.put(SW_ConcurrencyPackage.eNS_URI,   URI.createURI(PMARTE_SWCONC));
		prMap.put(SW_BrokeringPackage.eNS_URI,     URI.createURI(PMARTE_SWBROKE));
		prMap.put(SW_InteractionPackage.eNS_URI,   URI.createURI(PMARTE_SWINTER));
		prMap.put(GCMPackage.eNS_URI,              URI.createURI(PMARTE_GCM));
		prMap.put(GQAMPackage.eNS_URI,             URI.createURI(PMARTE_GQAM));
		prMap.put(SAMPackage.eNS_URI,              URI.createURI(PMARTE_SAM));
		prMap.put(PAMPackage.eNS_URI,              URI.createURI(PMARTE_PAM));
		prMap.put(RSMPackage.eNS_URI,              URI.createURI(PMARTE_RSM));
		prMap.put(VSLPackage.eNS_URI,              URI.createURI(PMARTE_VSL));
		prMap.put(DataTypesPackage.eNS_URI,        URI.createURI(PMARTE_DATATYPES));
		prMap.put(VariablesPackage.eNS_URI,        URI.createURI(PMARTE_VAR));
		prMap.put(OperatorsPackage.eNS_URI,        URI.createURI(PMARTE_OPER));
	}

	/**
	 * 変換実行.
	 * @exception IOException
	 */
	public final void execute()
	           throws IOException{
		// 入力リソース、出力リソース、コンテキスト、変換元エクステント、変換先エクステントを定義
		List<Resource> inReses = new ArrayList<>();
		inputs_.stream().forEach(input->
			inReses.add(resSet_.getResource(URI.createFileURI(new File(input).getAbsolutePath()), true))
		);

		List<Resource> outReses = new ArrayList<>();
		outputs_.stream().forEach(output->
			outReses.add(resSet_.createResource(URI.createFileURI(new File(output).getAbsolutePath())))
		);

		ExecutionContextImpl context = new ExecutionContextImpl();
		context.setConfigProperty("keepModeling", true);
		context.setLog(new WriterLog(new OutputStreamWriter(System.out)));

		List<ModelExtent> extents = new ArrayList<>();
		inReses.stream().forEach(inRes-> extents.add(new BasicModelExtent(inRes.getContents())));
		outReses.stream().forEach(outRes-> extents.add(new BasicModelExtent()));

		// 変換器を定義して実行
		TransformationExecutor executor = new TransformationExecutor(URI.createFileURI(new File(xform_).getAbsolutePath()));
		ExecutionDiagnostic    result   = executor.execute(context, extents.toArray(new BasicModelExtent[]{}));
		if (result.getSeverity() == Diagnostic.OK){
			// 出力リソースに内容を保存
			for (int i = 0; i < outReses.size(); i++){
				outReses.get(i).getContents().addAll(extents.get(inReses.size() + i).getContents());
				outReses.get(i).save(Collections.emptyMap());
			}
		}else {
			for (Diagnostic d: result.getChildren()){System.err.println(d);}
		}
	}

	/**
	 * メイン処理.
	 * @param args[0] 入力ファイル(カンマ区切り複数可)
	 * @param args[1] 変換コード
	 * @param args[2] 出力ファイル(カンマ区切り複数可)
	 * @param args[3] Papyrus SysMLフォルダ
	 * @param args[4] Papyrus MARTEフォルダ
	 * @exception IOException
	 */
	public static void main(String[] args)
	            throws IOException{
		if (5 <= args.length){
			new QVToCLI(args[0], args[1], args[2], args[3], args[4]).execute();
		}else{
			System.err.println("入力ファイル、変換コード、出力ファイル、Papyrus SysMLフォルダ、Papyrus MARTEフォルダを指定してください.");
			System.err.println("ex. java -jar qvtocli.jar /project/a1.uml,/project/a2.uml /project/b.qvto /project/c1.xml,/project/c2.xml /eclipse/dropins/papyrus.sysml /eclipse/dropins/papyrus.marte");
		}
	}
}
