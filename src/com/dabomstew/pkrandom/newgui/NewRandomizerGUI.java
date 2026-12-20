package com.dabomstew.pkrandom.newgui;

/*----------------------------------------------------------------------------*/
/*--  NewRandomizerGUI.java - the main GUI for the randomizer, containing   --*/
/*--                          the various options available and such        --*/
/*--                                                                        --*/
/*--  Part of "Universal Pokemon Randomizer ZX" by the UPR-ZX team          --*/
/*--  Modified / Extended by GAS1312 (2026)                                 --*/
/*--  Originally part of "Universal Pokemon Randomizer" by Dabomstew        --*/
/*--  Pokemon and any associated names and the like are                     --*/
/*--  trademark and (C) Nintendo 1996-2020.                                 --*/
/*--                                                                        --*/
/*--  The custom code written here is licensed under the terms of the GPL:  --*/
/*--                                                                        --*/
/*--  This program is free software: you can redistribute it and/or modify  --*/
/*--  it under the terms of the GNU General Public License as published by  --*/
/*--  the Free Software Foundation, either version 3 of the License, or     --*/
/*--  (at your option) any later version.                                   --*/
/*--                                                                        --*/
/*--  This program is distributed in the hope that it will be useful,       --*/
/*--  but WITHOUT ANY WARRANTY; without even the implied warranty of        --*/
/*--  MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the          --*/
/*--  GNU General Public License for more details.                          --*/
/*--                                                                        --*/
/*--  You should have received a copy of the GNU General Public License     --*/
/*--  along with this program. If not, see <http://www.gnu.org/licenses/>.  --*/
/*----------------------------------------------------------------------------*/

import com.dabomstew.pkrandom.*;
import com.dabomstew.pkrandom.cli.CliRandomizer;
import com.dabomstew.pkrandom.constants.GlobalConstants;
import com.dabomstew.pkrandom.exceptions.CannotWriteToLocationException;
import com.dabomstew.pkrandom.exceptions.EncryptedROMException;
import com.dabomstew.pkrandom.exceptions.InvalidSupplementFilesException;
import com.dabomstew.pkrandom.exceptions.RandomizationException;
import com.dabomstew.pkrandom.pokemon.ExpCurve;
import com.dabomstew.pkrandom.pokemon.GenRestrictions;
import com.dabomstew.pkrandom.pokemon.Pokemon;
import com.dabomstew.pkrandom.pokemon.Type;
import com.dabomstew.pkrandom.romhandlers.*;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.plaf.FontUIResource;
import javax.swing.text.StyleContext;
import com.intellij.uiDesigner.core.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class NewRandomizerGUI {
    private JTabbedPane tabbedPane1;
    private JCheckBox raceModeCheckBox;
    private JButton openROMButton;
    private JButton randomizeSaveButton;
    private JButton premadeSeedButton;
    private JButton settingsButton;
    private JButton loadSettingsButton;
    private JButton saveSettingsButton;
    private JPanel mainPanel;
    private JRadioButton pbsUnchangedRadioButton;
    private JRadioButton pbsShuffleRadioButton;
    private JRadioButton pbsRandomRadioButton;
    private JRadioButton pbsLegendariesSlowRadioButton;
    private JRadioButton pbsStrongLegendariesSlowRadioButton;
    private JRadioButton pbsAllMediumFastRadioButton;
    private JCheckBox pbsStandardizeEXPCurvesCheckBox;
    private JCheckBox pbsFollowEvolutionsCheckBox;
    private JCheckBox pbsUpdateBaseStatsCheckBox;
    private JCheckBox ptIsDualTypeCheckBox;
    private JRadioButton ptUnchangedRadioButton;
    private JRadioButton ptRandomFollowEvolutionsRadioButton;
    private JRadioButton ptRandomCompletelyRadioButton;
    private JRadioButton paUnchangedRadioButton;
    private JRadioButton paRandomRadioButton;
    private JCheckBox paAllowWonderGuardCheckBox;
    private JCheckBox paFollowEvolutionsCheckBox;
    private JCheckBox paTrappingAbilitiesCheckBox;
    private JCheckBox paNegativeAbilitiesCheckBox;
    private JCheckBox paBadAbilitiesCheckBox;
    private JRadioButton peUnchangedRadioButton;
    private JRadioButton peRandomRadioButton;
    private JCheckBox peSimilarStrengthCheckBox;
    private JCheckBox peSameTypingCheckBox;
    private JCheckBox peLimitEvolutionsToThreeCheckBox;
    private JCheckBox peForceChangeCheckBox;
    private JCheckBox peChangeImpossibleEvosCheckBox;
    private JCheckBox peMakeEvolutionsEasierCheckBox;
    private JRadioButton spUnchangedRadioButton;
    private JRadioButton spCustomRadioButton;
    private JRadioButton spRandomCompletelyRadioButton;
    private JRadioButton spRandomTwoEvosRadioButton;
    private JComboBox<String> spComboBox1;
    private JComboBox<String> spComboBox2;
    private JComboBox<String> spComboBox3;
    private JCheckBox spRandomizeStarterHeldItemsCheckBox;
    private JCheckBox spBanBadItemsCheckBox;
    private JRadioButton stpUnchangedRadioButton;
    private JRadioButton stpSwapLegendariesSwapStandardsRadioButton;
    private JRadioButton stpRandomCompletelyRadioButton;
    private JRadioButton stpRandomSimilarStrengthRadioButton;
    private JCheckBox stpLimitMainGameLegendariesCheckBox;
    private JCheckBox stpRandomize600BSTCheckBox;
    private JRadioButton igtUnchangedRadioButton;
    private JRadioButton igtRandomizeGivenPokemonOnlyRadioButton;
    private JRadioButton igtRandomizeBothRequestedGivenRadioButton;
    private JCheckBox igtRandomizeNicknamesCheckBox;
    private JCheckBox igtRandomizeOTsCheckBox;
    private JCheckBox igtRandomizeIVsCheckBox;
    private JCheckBox igtRandomizeItemsCheckBox;
    private JCheckBox mdRandomizeMovePowerCheckBox;
    private JCheckBox mdRandomizeMoveAccuracyCheckBox;
    private JCheckBox mdRandomizeMovePPCheckBox;
    private JCheckBox mdRandomizeMoveTypesCheckBox;
    private JCheckBox mdRandomizeMoveCategoryCheckBox;
    private JCheckBox mdUpdateMovesCheckBox;
    private JCheckBox mdLegacyCheckBox;
    private JRadioButton pmsUnchangedRadioButton;
    private JRadioButton pmsRandomPreferringSameTypeRadioButton;
    private JRadioButton pmsRandomCompletelyRadioButton;
    private JRadioButton pmsMetronomeOnlyModeRadioButton;
    private JCheckBox pmsGuaranteedLevel1MovesCheckBox;
    private JCheckBox pmsReorderDamagingMovesCheckBox;
    private JCheckBox pmsNoGameBreakingMovesCheckBox;
    private JCheckBox pmsForceGoodDamagingCheckBox;
    private JSlider pmsGuaranteedLevel1MovesSlider;
    private JSlider pmsForceGoodDamagingSlider;
    private JCheckBox tpRivalCarriesStarterCheckBox;
    private JCheckBox tpSimilarStrengthCheckBox;
    private JCheckBox tpWeightTypesCheckBox;
    private JCheckBox tpDontUseLegendariesCheckBox;
    private JCheckBox tpNoEarlyWonderGuardCheckBox;
    private JCheckBox tpRandomizeTrainerNamesCheckBox;
    private JCheckBox tpRandomizeTrainerClassNamesCheckBox;
    private JCheckBox tpForceFullyEvolvedAtCheckBox;
    private JSlider tpForceFullyEvolvedAtSlider;
    private JSlider tpPercentageLevelModifierSlider;
    private JCheckBox tpEliteFourUniquePokemonCheckBox;
    private JSpinner tpEliteFourUniquePokemonSpinner;
    private JCheckBox tpPercentageLevelModifierCheckBox;
    private JRadioButton wpUnchangedRadioButton;
    private JRadioButton wpRandomRadioButton;
    private JRadioButton wpArea1To1RadioButton;
    private JRadioButton wpGlobal1To1RadioButton;
    private JRadioButton wpARNoneRadioButton;
    private JRadioButton wpARSimilarStrengthRadioButton;
    private JRadioButton wpARCatchEmAllModeRadioButton;
    private JRadioButton wpARTypeThemeAreasRadioButton;
    private JCheckBox wpUseTimeBasedEncountersCheckBox;
    private JCheckBox wpDontUseLegendariesCheckBox;
    private JCheckBox wpSetMinimumCatchRateCheckBox;
    private JCheckBox wpRandomizeHeldItemsCheckBox;
    private JCheckBox wpBanBadItemsCheckBox;
    private JCheckBox wpBalanceShakingGrassPokemonCheckBox;
    private JCheckBox wpPercentageLevelModifierCheckBox;
    private JSlider wpPercentageLevelModifierSlider;
    private JSlider wpSetMinimumCatchRateSlider;
    private JRadioButton tmUnchangedRadioButton;
    private JRadioButton tmRandomRadioButton;
    private JCheckBox tmFullHMCompatibilityCheckBox;
    private JCheckBox tmLevelupMoveSanityCheckBox;
    private JCheckBox tmKeepFieldMoveTMsCheckBox;
    private JCheckBox tmForceGoodDamagingCheckBox;
    private JSlider tmForceGoodDamagingSlider;
    private JRadioButton thcUnchangedRadioButton;
    private JRadioButton thcRandomPreferSameTypeRadioButton;
    private JRadioButton thcRandomCompletelyRadioButton;
    private JRadioButton thcFullCompatibilityRadioButton;
    private JRadioButton mtUnchangedRadioButton;
    private JRadioButton mtRandomRadioButton;
    private JCheckBox mtLevelupMoveSanityCheckBox;
    private JCheckBox mtKeepFieldMoveTutorsCheckBox;
    private JCheckBox mtForceGoodDamagingCheckBox;
    private JSlider mtForceGoodDamagingSlider;
    private JRadioButton mtcUnchangedRadioButton;
    private JRadioButton mtcRandomPreferSameTypeRadioButton;
    private JRadioButton mtcRandomCompletelyRadioButton;
    private JRadioButton mtcFullCompatibilityRadioButton;
    private JRadioButton fiUnchangedRadioButton;
    private JRadioButton fiShuffleRadioButton;
    private JRadioButton fiRandomRadioButton;
    private JRadioButton fiRandomEvenDistributionRadioButton;
    private JCheckBox fiBanBadItemsCheckBox;
    private JRadioButton shUnchangedRadioButton;
    private JRadioButton shShuffleRadioButton;
    private JRadioButton shRandomRadioButton;
    private JCheckBox shBanOverpoweredShopItemsCheckBox;
    private JCheckBox shBanBadItemsCheckBox;
    private JCheckBox shBanRegularShopItemsCheckBox;
    private JCheckBox shBalanceShopItemPricesCheckBox;
    private JCheckBox shGuaranteeEvolutionItemsCheckBox;
    private JCheckBox shGuaranteeXItemsCheckBox;
    private JCheckBox miscBWExpPatchCheckBox;
    private JCheckBox miscNerfXAccuracyCheckBox;
    private JCheckBox miscFixCritRateCheckBox;
    private JCheckBox miscFastestTextCheckBox;
    private JCheckBox miscRunningShoesIndoorsCheckBox;
    private JCheckBox miscRandomizePCPotionCheckBox;
    private JCheckBox miscAllowPikachuEvolutionCheckBox;
    private JCheckBox miscGiveNationalDexAtCheckBox;
    private JCheckBox miscUpdateTypeEffectivenessCheckBox;
    private JCheckBox miscLowerCasePokemonNamesCheckBox;
    private JCheckBox miscRandomizeCatchingTutorialCheckBox;
    private JCheckBox miscBanLuckyEggCheckBox;
    private JCheckBox miscNoFreeLuckyEggCheckBox;
    private JCheckBox miscBanBigMoneyManiacCheckBox;
    private JPanel pokemonAbilitiesPanel;
    private JPanel moveTutorPanel;
    private JPanel mtMovesPanel;
    private JPanel mtCompatPanel;
    private JLabel mtNoExistLabel;
    private JPanel shopItemsPanel;
    private JLabel mtNoneAvailableLabel;
    private JPanel miscTweaksPanel;
    private JLabel gameMascotLabel;
    private JPanel baseTweaksPanel;
    private JLabel romNameLabel;
    private JLabel romCodeLabel;
    private JLabel romSupportLabel;
    private JLabel websiteLinkLabel;
    private JCheckBox tmNoGameBreakingMovesCheckBox;
    private JCheckBox mtNoGameBreakingMovesCheckBox;
    private JCheckBox limitPokemonCheckBox;
    private JButton limitPokemonButton;
    private JCheckBox tpAllowAlternateFormesCheckBox;
    private JLabel versionLabel;
    private JCheckBox pbsFollowMegaEvosCheckBox;
    private JCheckBox paFollowMegaEvosCheckBox;
    private JCheckBox ptFollowMegaEvosCheckBox;
    private JCheckBox spAllowAltFormesCheckBox;
    private JCheckBox stpAllowAltFormesCheckBox;
    private JCheckBox stpSwapMegaEvosCheckBox;
    private JCheckBox tpSwapMegaEvosCheckBox;
    private JCheckBox wpAllowAltFormesCheckBox;
    private JCheckBox tpDoubleBattleModeCheckBox;
    private JCheckBox tpBossTrainersCheckBox;
    private JCheckBox tpImportantTrainersCheckBox;
    private JCheckBox tpRegularTrainersCheckBox;
    private JSpinner tpBossTrainersSpinner;
    private JSpinner tpImportantTrainersSpinner;
    private JSpinner tpRegularTrainersSpinner;
    private JLabel tpAdditionalPokemonForLabel;
    private JCheckBox peAllowAltFormesCheckBox;
    private JCheckBox miscSOSBattlesCheckBox;
    private JCheckBox tpRandomShinyTrainerPokemonCheckBox;
    private JRadioButton totpUnchangedRadioButton;
    private JRadioButton totpRandomRadioButton;
    private JRadioButton totpRandomSimilarStrengthRadioButton;
    private JRadioButton totpAllyUnchangedRadioButton;
    private JRadioButton totpAllyRandomRadioButton;
    private JRadioButton totpAllyRandomSimilarStrengthRadioButton;
    private JPanel totpAllyPanel;
    private JPanel totpAuraPanel;
    private JRadioButton totpAuraUnchangedRadioButton;
    private JRadioButton totpAuraRandomRadioButton;
    private JRadioButton totpAuraRandomSameStrengthRadioButton;
    private JCheckBox totpPercentageLevelModifierCheckBox;
    private JSlider totpPercentageLevelModifierSlider;
    private JCheckBox totpRandomizeHeldItemsCheckBox;
    private JCheckBox totpAllowAltFormesCheckBox;
    private JPanel totpPanel;
    private JCheckBox pmsEvolutionMovesCheckBox;
    private JComboBox<String> pbsUpdateComboBox;
    private JComboBox<String> mdUpdateComboBox;
    private JLabel wikiLinkLabel;
    private JCheckBox paWeighDuplicatesTogetherCheckBox;
    private JCheckBox miscBalanceStaticLevelsCheckBox;
    private JCheckBox miscRetainAltFormesCheckBox;
    private JComboBox pbsEXPCurveComboBox;
    private JCheckBox miscRunWithoutRunningShoesCheckBox;
    private JCheckBox peRemoveTimeBasedEvolutionsCheckBox;
    private JCheckBox tmFollowEvolutionsCheckBox;
    private JCheckBox mtFollowEvolutionsCheckBox;
    private JCheckBox stpPercentageLevelModifierCheckBox;
    private JSlider stpPercentageLevelModifierSlider;
    private JCheckBox stpFixMusicCheckBox;
    private JCheckBox miscFasterHPAndEXPBarsCheckBox;
    private JCheckBox tpBossTrainersItemsCheckBox;
    private JCheckBox tpImportantTrainersItemsCheckBox;
    private JCheckBox tpRegularTrainersItemsCheckBox;
    private JLabel tpHeldItemsLabel;
    private JCheckBox tpConsumableItemsOnlyCheckBox;
    private JCheckBox tpSensibleItemsCheckBox;
    private JCheckBox tpHighestLevelGetsItemCheckBox;
    private JPanel pickupItemsPanel;
    private JRadioButton puUnchangedRadioButton;
    private JRadioButton puRandomRadioButton;
    private JCheckBox puBanBadItemsCheckBox;
    private JCheckBox miscForceChallengeModeCheckBox;
    private JCheckBox pbsAssignEvoStatsRandomlyCheckBox;
    private JCheckBox noIrregularAltFormesCheckBox;
    private JRadioButton peRandomEveryLevelRadioButton;
    private JCheckBox miscFastDistortionWorldCheckBox;
    private JComboBox tpComboBox;
    private JCheckBox tpBetterMovesetsCheckBox;
    private JCheckBox paEnsureTwoAbilitiesCheckbox;
    private JCheckBox miscUpdateRotomFormeTypingCheckBox;
    private JCheckBox miscDisableLowHPMusicCheckBox;

    // Custom Italian/Extended controls
    private static class ComboOption {
        final int value;
        final String label;

        ComboOption(int value, String label) {
            this.value = value;
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private JCheckBox genExportLevelCapsCheckBox;
    private JComboBox<ComboOption> genPresetComboBox;
    private JButton genPresetApplyButton;
    private JPanel genIntroPanel;
    private JComboBox<ComboOption> genIntroModComboBox;
    private JComboBox<String> genIntroCustomComboBox;

    private JRadioButton spSameTypeBaseRadioButton;
    private JComboBox<ComboOption> spSameTypeComboBox;
    private JRadioButton spTriangleRadioButton;
    private JRadioButton spNoEvoRadioButton;
    private JPanel spFilterPanel;
    private JLabel[] spFilterSlotLabels = new JLabel[3];
    @SuppressWarnings("unchecked")
    private JComboBox<ComboOption>[] spFilterTypeCombos = new JComboBox[3];
    @SuppressWarnings("unchecked")
    private JComboBox<ComboOption>[] spFilterGenCombos = new JComboBox[3];
    @SuppressWarnings("unchecked")
    private JComboBox<ComboOption>[] spFilterEvoCombos = new JComboBox[3];

    private JCheckBox pmsEarlyGameMoveSafetyCheckBox;
    private JCheckBox wpKeepLegendariesSeparateCheckBox;
    private JLabel wpEvoStageLabel;
    private JComboBox<ComboOption> wpEvoStageComboBox;
    private JCheckBox shGuaranteeTMItemsCheckBox;

    private static String configuredLanguage = "it";
    private static String cachedLatestVersionString = null;
    private boolean isSwitchingLanguage = false;
    private JLabel genLangLabel;
    private JComboBox<String> genLangComboBox;
    private JButton spCustomSetAllRandomButton;
    private JCheckBox tpKeepLegendariesSeparateCheckBox;
    private JLabel tpEvoStageLabel;
    private JComboBox<ComboOption> tpEvoStageComboBox;
    private JCheckBox totpKeepLegendariesSeparateCheckBox;
    private JLabel totpEvoStageLabel;
    private JComboBox<ComboOption> totpEvoStageComboBox;

    private static JFrame frame;

    private static String launcherInput = "";
    public static boolean usedLauncher = false;

    private GenRestrictions currentRestrictions;
    private OperationDialog opDialog;

    private ResourceBundle bundle;
    protected RomHandler.Factory[] checkHandlers;
    private RomHandler romHandler;

    private boolean presetMode = false;
    private boolean initialPopup = true;
    private boolean showInvalidRomPopup = true;

    private List<JCheckBox> tweakCheckBoxes;
    private JPanel liveTweaksPanel = new JPanel();

    private JFileChooser romOpenChooser = new JFileChooser();
    private JFileChooser romSaveChooser = new JFileChooser();
    private JFileChooser qsOpenChooser = new JFileChooser();
    private JFileChooser qsSaveChooser = new JFileChooser();
    private JFileChooser qsUpdateChooser = new JFileChooser();
    private JFileChooser gameUpdateChooser = new JFileChooser();

    private JPopupMenu settingsMenu;
    private JMenuItem customNamesEditorMenuItem;
    private JMenuItem applyGameUpdateMenuItem;
    private JMenuItem removeGameUpdateMenuItem;
    private JMenuItem loadGetSettingsMenuItem;
    private JMenuItem keepOrUnloadGameAfterRandomizingMenuItem;
    private JMenuItem batchRandomizationMenuItem;

    private ImageIcon emptyIcon = new ImageIcon(getClass().getResource("/com/dabomstew/pkrandom/newgui/emptyIcon.png"));
    private boolean haveCheckedCustomNames, unloadGameOnSuccess;
    private Map<String, String> gameUpdates = new TreeMap<>();

    private List<String> trainerSettings = new ArrayList<>();
    private List<String> trainerSettingToolTips = new ArrayList<>();
    private final int TRAINER_UNCHANGED = 0, TRAINER_RANDOM = 1, TRAINER_RANDOM_EVEN = 2, TRAINER_RANDOM_EVEN_MAIN = 3,
                        TRAINER_TYPE_THEMED = 4, TRAINER_TYPE_THEMED_ELITE4_GYMS = 5;

    private BatchRandomizationSettings batchRandomizationSettings;

    public NewRandomizerGUI() {
        $$$setupUI$$$();
        ToolTipManager.sharedInstance().setInitialDelay(400);
        ToolTipManager.sharedInstance().setDismissDelay(Integer.MAX_VALUE);
        bundle = ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle");
        testForRequiredConfigs();
        checkHandlers = new RomHandler.Factory[] { new Gen1RomHandler.Factory(), new Gen2RomHandler.Factory(),
                new Gen3RomHandler.Factory(), new Gen4RomHandler.Factory(), new Gen5RomHandler.Factory(),
                new Gen6RomHandler.Factory(), new Gen7RomHandler.Factory() };

        haveCheckedCustomNames = false;
        attemptReadConfig();
        initExplicit();
        initTweaksPanel();
        initFileChooserDirectories();

        boolean canWrite = attemptWriteConfig();
        if (!canWrite) {
            JOptionPane.showMessageDialog(null, bundle.getString("GUI.cantWriteConfigFile"));
        }

        if (!haveCheckedCustomNames) {
            checkCustomNames();
        }

        if (cachedLatestVersionString != null) {
            websiteLinkLabel.setText(String.format(bundle.getString("GUI.websiteLinkLabel.text"), cachedLatestVersionString));
        } else {
            new Thread(() -> {
                String latestVersionString = "???";

                try {

                    URL url = new URL(SysConstants.API_URL_ZX);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");
                    conn.setRequestProperty("Accept", "application/json");
                    conn.setConnectTimeout(2000);
                    conn.setReadTimeout(2000);

                    BufferedReader br = new BufferedReader(new InputStreamReader((conn.getInputStream())));

                    String output;
                    while ((output = br.readLine()) != null) {
                        String[] a = output.split("tag_name\":\"");
                        if (a.length > 1) {
                            latestVersionString = a[1].split("\",")[0];
                        }
                    }

                    conn.disconnect();

                } catch (Exception e) {
                    e.printStackTrace();
                }

                // If the release version is newer than this version, bold it to make it more obvious.
                if (Version.isReleaseVersionNewer(latestVersionString)) {
                    latestVersionString = String.format("<b>%s</b>", latestVersionString);
                }
                cachedLatestVersionString = latestVersionString;
                String finalLatestVersionString = latestVersionString;
                SwingUtilities.invokeLater(() -> {
                    websiteLinkLabel.setText(String.format(bundle.getString("GUI.websiteLinkLabel.text"), finalLatestVersionString));
                });
            }).run();
        }

        frame.setTitle(String.format(bundle.getString("GUI.windowTitle"),Version.VERSION_STRING));

        openROMButton.addActionListener(e -> loadROM());
        pbsUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        pbsShuffleRadioButton.addActionListener(e -> enableOrDisableSubControls());
        pbsRandomRadioButton.addActionListener(e -> enableOrDisableSubControls());
        pbsFollowMegaEvosCheckBox.addActionListener(e -> enableOrDisableSubControls());
        pbsFollowEvolutionsCheckBox.addActionListener(e -> enableOrDisableSubControls());
        pbsStandardizeEXPCurvesCheckBox.addActionListener(e -> enableOrDisableSubControls());
        paUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        paRandomRadioButton.addActionListener(e -> enableOrDisableSubControls());
        peUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        peRandomRadioButton.addActionListener(e -> enableOrDisableSubControls());
        peRandomEveryLevelRadioButton.addActionListener(e -> enableOrDisableSubControls());
        peAllowAltFormesCheckBox.addActionListener(e -> enableOrDisableSubControls());
        spUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        spCustomRadioButton.addActionListener(e -> enableOrDisableSubControls());
        spRandomCompletelyRadioButton.addActionListener(e -> enableOrDisableSubControls());
        spRandomTwoEvosRadioButton.addActionListener(e -> enableOrDisableSubControls());
        spSameTypeBaseRadioButton.addActionListener(e -> enableOrDisableSubControls());
        spTriangleRadioButton.addActionListener(e -> enableOrDisableSubControls());
        spNoEvoRadioButton.addActionListener(e -> enableOrDisableSubControls());
        spComboBox1.addActionListener(e -> enableOrDisableSubControls());
        spComboBox2.addActionListener(e -> enableOrDisableSubControls());
        spComboBox3.addActionListener(e -> enableOrDisableSubControls());
        genIntroModComboBox.addActionListener(e -> enableOrDisableSubControls());
        genPresetApplyButton.addActionListener(e -> applySelectedPreset());
        genLangComboBox.addActionListener(e -> onLanguageSelectionChanged());
        spCustomSetAllRandomButton.addActionListener(e -> setAllCustomStartersRandom());
        stpUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        stpSwapLegendariesSwapStandardsRadioButton.addActionListener(e -> enableOrDisableSubControls());
        stpRandomCompletelyRadioButton.addActionListener(e -> enableOrDisableSubControls());
        stpRandomSimilarStrengthRadioButton.addActionListener(e -> enableOrDisableSubControls());
        stpPercentageLevelModifierCheckBox.addActionListener(e -> enableOrDisableSubControls());
        igtUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        igtRandomizeGivenPokemonOnlyRadioButton.addActionListener(e -> enableOrDisableSubControls());
        igtRandomizeBothRequestedGivenRadioButton.addActionListener(e -> enableOrDisableSubControls());
        pmsUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        pmsRandomPreferringSameTypeRadioButton.addActionListener(e -> enableOrDisableSubControls());
        pmsRandomCompletelyRadioButton.addActionListener(e -> enableOrDisableSubControls());
        pmsMetronomeOnlyModeRadioButton.addActionListener(e -> enableOrDisableSubControls());
        pmsGuaranteedLevel1MovesCheckBox.addActionListener(e -> enableOrDisableSubControls());
        pmsForceGoodDamagingCheckBox.addActionListener(e -> enableOrDisableSubControls());
        tpForceFullyEvolvedAtCheckBox.addActionListener(e -> enableOrDisableSubControls());
        tpPercentageLevelModifierCheckBox.addActionListener(e -> enableOrDisableSubControls());
        tpEliteFourUniquePokemonCheckBox.addActionListener(e -> enableOrDisableSubControls());
        wpUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        wpRandomRadioButton.addActionListener(e -> enableOrDisableSubControls());
        wpArea1To1RadioButton.addActionListener(e -> enableOrDisableSubControls());
        wpGlobal1To1RadioButton.addActionListener(e -> enableOrDisableSubControls());
        wpSetMinimumCatchRateCheckBox.addActionListener(e -> enableOrDisableSubControls());
        wpRandomizeHeldItemsCheckBox.addActionListener(e -> enableOrDisableSubControls());
        wpPercentageLevelModifierCheckBox.addActionListener(e -> enableOrDisableSubControls());
        tmUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        tmRandomRadioButton.addActionListener(e -> enableOrDisableSubControls());
        tmForceGoodDamagingCheckBox.addActionListener(e -> enableOrDisableSubControls());
        thcUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        thcRandomPreferSameTypeRadioButton.addActionListener(e -> enableOrDisableSubControls());
        thcRandomCompletelyRadioButton.addActionListener(e -> enableOrDisableSubControls());
        thcFullCompatibilityRadioButton.addActionListener(e -> enableOrDisableSubControls());
        mtUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        mtRandomRadioButton.addActionListener(e -> enableOrDisableSubControls());
        mtForceGoodDamagingCheckBox.addActionListener(e -> enableOrDisableSubControls());
        mtcUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        mtcRandomPreferSameTypeRadioButton.addActionListener(e -> enableOrDisableSubControls());
        mtcRandomCompletelyRadioButton.addActionListener(e -> enableOrDisableSubControls());
        mtcFullCompatibilityRadioButton.addActionListener(e -> enableOrDisableSubControls());
        fiUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        fiShuffleRadioButton.addActionListener(e -> enableOrDisableSubControls());
        fiRandomRadioButton.addActionListener(e -> enableOrDisableSubControls());
        fiRandomEvenDistributionRadioButton.addActionListener(e -> enableOrDisableSubControls());
        shUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        shShuffleRadioButton.addActionListener(e -> enableOrDisableSubControls());
        shRandomRadioButton.addActionListener(e -> enableOrDisableSubControls());
        puUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        puRandomRadioButton.addActionListener(e -> enableOrDisableSubControls());
        websiteLinkLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Desktop desktop = java.awt.Desktop.getDesktop();
                try {
                    desktop.browse(new URI(SysConstants.WEBSITE_URL_ZX));
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        wikiLinkLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Desktop desktop = java.awt.Desktop.getDesktop();
                try {
                    desktop.browse(new URI(SysConstants.WIKI_URL_ZX));
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        randomizeSaveButton.addActionListener(e -> saveROM());
        premadeSeedButton.addActionListener(e -> presetLoader());
        loadSettingsButton.addActionListener(e -> loadQS());
        saveSettingsButton.addActionListener(e -> saveQS());
        settingsButton.addActionListener(e -> settingsMenu.show(settingsButton,0,settingsButton.getHeight()));
        customNamesEditorMenuItem.addActionListener(e -> new CustomNamesEditorDialog(frame));
        applyGameUpdateMenuItem.addActionListener(e -> applyGameUpdateMenuItemActionPerformed());
        removeGameUpdateMenuItem.addActionListener(e -> removeGameUpdateMenuItemActionPerformed());
        loadGetSettingsMenuItem.addActionListener(e -> loadGetSettingsMenuItemActionPerformed());
        keepOrUnloadGameAfterRandomizingMenuItem.addActionListener(e -> keepOrUnloadGameAfterRandomizingMenuItemActionPerformed());
        limitPokemonButton.addActionListener(e -> {
            NewGenerationLimitDialog gld = new NewGenerationLimitDialog(frame, currentRestrictions,
                    romHandler.generationOfPokemon(), romHandler.forceSwapStaticMegaEvos());
            if (gld.pressedOK()) {
                currentRestrictions = gld.getChoice();
                if (currentRestrictions != null && !currentRestrictions.allowTrainerSwapMegaEvolvables(
                        romHandler.forceSwapStaticMegaEvos(), isTrainerSetting(TRAINER_TYPE_THEMED) ||
                                isTrainerSetting(TRAINER_TYPE_THEMED_ELITE4_GYMS))) {
                    tpSwapMegaEvosCheckBox.setEnabled(false);
                    tpSwapMegaEvosCheckBox.setSelected(false);
                }
            }
        });
        limitPokemonCheckBox.addActionListener(e -> enableOrDisableSubControls());
        tpAllowAlternateFormesCheckBox.addActionListener(e -> enableOrDisableSubControls());
        tpBossTrainersCheckBox.addActionListener(e -> enableOrDisableSubControls());
        tpImportantTrainersCheckBox.addActionListener(e -> enableOrDisableSubControls());
        tpRegularTrainersCheckBox.addActionListener(e -> enableOrDisableSubControls());
        tpBossTrainersItemsCheckBox.addActionListener(e -> enableOrDisableSubControls());
        tpImportantTrainersItemsCheckBox.addActionListener(e -> enableOrDisableSubControls());
        tpRegularTrainersItemsCheckBox.addActionListener(e -> enableOrDisableSubControls());
        totpUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        totpRandomRadioButton.addActionListener(e -> enableOrDisableSubControls());
        totpRandomSimilarStrengthRadioButton.addActionListener(e -> enableOrDisableSubControls());
        totpAllyUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        totpAllyRandomRadioButton.addActionListener(e -> enableOrDisableSubControls());
        totpAllyRandomSimilarStrengthRadioButton.addActionListener(e -> enableOrDisableSubControls());
        totpPercentageLevelModifierCheckBox.addActionListener(e -> enableOrDisableSubControls());
        pbsUpdateBaseStatsCheckBox.addActionListener(e -> enableOrDisableSubControls());
        mdUpdateMovesCheckBox.addActionListener(e -> enableOrDisableSubControls());
        frame.addComponentListener(new ComponentListener() {
            @Override
            public void componentResized(ComponentEvent e) {

            }

            @Override
            public void componentMoved(ComponentEvent e) {

            }

            @Override
            public void componentShown(ComponentEvent e) {
                showInitialPopup();
            }

            @Override
            public void componentHidden(ComponentEvent e) {

            }
        });
        ptUnchangedRadioButton.addActionListener(e -> enableOrDisableSubControls());
        ptRandomFollowEvolutionsRadioButton.addActionListener(e -> enableOrDisableSubControls());
        ptRandomCompletelyRadioButton.addActionListener(e -> enableOrDisableSubControls());
        spRandomizeStarterHeldItemsCheckBox.addActionListener(e -> enableOrDisableSubControls());
        tmLevelupMoveSanityCheckBox.addActionListener(e -> enableOrDisableSubControls());
        mtLevelupMoveSanityCheckBox.addActionListener(e -> enableOrDisableSubControls());
        noIrregularAltFormesCheckBox.addActionListener(e -> enableOrDisableSubControls());
        ptIsDualTypeCheckBox.addActionListener(e->enableOrDisableSubControls());
        tpComboBox.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                enableOrDisableSubControls();
            }
        });
        batchRandomizationMenuItem.addActionListener(e -> batchRandomizationSettingsDialog());
    }

    private void showInitialPopup() {
        if (!usedLauncher) {
            String message = bundle.getString("GUI.pleaseUseTheLauncher");
            Object[] messages = {message};
            JOptionPane.showMessageDialog(frame, messages);
        }
        if (initialPopup) {
            String message = String.format(bundle.getString("GUI.firstStart"),Version.VERSION_STRING);
            JLabel label = new JLabel(bundle.getString("GUI.firstStartLink"));
            label.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    Desktop desktop = java.awt.Desktop.getDesktop();
                    try {
                        desktop.browse(new URI(SysConstants.WIKI_URL_ZX));
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });
            label.setCursor(new java.awt.Cursor(Cursor.HAND_CURSOR));
            Object[] messages = {message,label};
            JOptionPane.showMessageDialog(frame, messages);
            initialPopup = false;
            attemptWriteConfig();
        }
    }

    private void showInvalidRomPopup() {
        if (showInvalidRomPopup) {
            String message = String.format(bundle.getString("GUI.invalidRomMessage"));
            JLabel label = new JLabel("<html><b>Randomizing ROM hacks or bad ROM dumps is not supported and may cause issues.</b>");
            JCheckBox checkbox = new JCheckBox("Don't show this again");
            Object[] messages = {message, label, checkbox};
            Object[] options = {"OK"};
            JOptionPane.showOptionDialog(frame,
                    messages,
                    "Invalid ROM detected",
                    JOptionPane.OK_OPTION,
                    JOptionPane.WARNING_MESSAGE,
                    null,
                    options,
                    null);
            showInvalidRomPopup = !checkbox.isSelected();
            attemptWriteConfig();
        }
    }

    private void initFileChooserDirectories() {
        romOpenChooser.setCurrentDirectory(new File(SysConstants.ROOT_PATH));
        romSaveChooser.setCurrentDirectory(new File(SysConstants.ROOT_PATH));
        if (new File(SysConstants.ROOT_PATH + "settings/").exists()) {
            qsOpenChooser.setCurrentDirectory(new File(SysConstants.ROOT_PATH + "settings/"));
            qsSaveChooser.setCurrentDirectory(new File(SysConstants.ROOT_PATH + "settings/"));
            qsUpdateChooser.setCurrentDirectory(new File(SysConstants.ROOT_PATH + "settings/"));
        } else {
            qsOpenChooser.setCurrentDirectory(new File(SysConstants.ROOT_PATH));
            qsSaveChooser.setCurrentDirectory(new File(SysConstants.ROOT_PATH));
            qsUpdateChooser.setCurrentDirectory(new File(SysConstants.ROOT_PATH));
        }
    }

    private void initExplicit() {

        versionLabel.setText(String.format(bundle.getString("GUI.versionLabel.text"), Version.VERSION_STRING));
        ImageIcon gasLogo = makeGasLogoIcon(24);
        if (gasLogo != null) {
            versionLabel.setIcon(gasLogo);
            versionLabel.setIconTextGap(8);
        }
        mtNoExistLabel.setVisible(false);
        mtNoneAvailableLabel.setVisible(false);
        baseTweaksPanel.add(liveTweaksPanel);
        liveTweaksPanel.setVisible(false);
        websiteLinkLabel.setCursor(new java.awt.Cursor(Cursor.HAND_CURSOR));
        wikiLinkLabel.setCursor(new java.awt.Cursor(Cursor.HAND_CURSOR));
        initExtendedControls();

        romOpenChooser.setFileFilter(new ROMFilter());

        romSaveChooser.setDialogType(javax.swing.JFileChooser.SAVE_DIALOG);
        romSaveChooser.setFileFilter(new ROMFilter());

        qsOpenChooser.setFileFilter(new QSFileFilter());

        qsSaveChooser.setDialogType(javax.swing.JFileChooser.SAVE_DIALOG);
        qsSaveChooser.setFileFilter(new QSFileFilter());

        qsUpdateChooser.setFileFilter(new QSFileFilter());

        settingsMenu = new JPopupMenu();

        SpinnerModel bossTrainerModel = new SpinnerNumberModel(
                1,
                1,
                5,
                1
        );
        SpinnerModel importantTrainerModel = new SpinnerNumberModel(
                1,
                1,
                5,
                1
        );
        SpinnerModel regularTrainerModel = new SpinnerNumberModel(
                1,
                1,
                5,
                1
        );

        SpinnerModel eliteFourUniquePokemonModel = new SpinnerNumberModel(
                1,
                1,
                2,
                1
        );

        List<String> keys = new ArrayList<>(bundle.keySet());
        Collections.sort(keys);
        for (String k: keys) {
            if (k.matches("^GUI\\.tpMain.*\\.text$")) {
                trainerSettings.add(bundle.getString(k));
                trainerSettingToolTips.add(k.replace("text","toolTipText"));
            }
        }

        tpBossTrainersSpinner.setModel(bossTrainerModel);
        tpImportantTrainersSpinner.setModel(importantTrainerModel);
        tpRegularTrainersSpinner.setModel(regularTrainerModel);
        tpEliteFourUniquePokemonSpinner.setModel(eliteFourUniquePokemonModel);

        customNamesEditorMenuItem = new JMenuItem();
        customNamesEditorMenuItem.setText(bundle.getString("GUI.customNamesEditorMenuItem.text"));
        settingsMenu.add(customNamesEditorMenuItem);

        loadGetSettingsMenuItem = new JMenuItem();
        loadGetSettingsMenuItem.setText(bundle.getString("GUI.loadGetSettingsMenuItem.text"));
        settingsMenu.add(loadGetSettingsMenuItem);

        applyGameUpdateMenuItem = new JMenuItem();
        applyGameUpdateMenuItem.setText(bundle.getString("GUI.applyGameUpdateMenuItem.text"));
        settingsMenu.add(applyGameUpdateMenuItem);

        removeGameUpdateMenuItem = new JMenuItem();
        removeGameUpdateMenuItem.setText(bundle.getString("GUI.removeGameUpdateMenuItem.text"));
        settingsMenu.add(removeGameUpdateMenuItem);

        keepOrUnloadGameAfterRandomizingMenuItem = new JMenuItem();
        if (this.unloadGameOnSuccess) {
            keepOrUnloadGameAfterRandomizingMenuItem.setText(bundle.getString("GUI.keepGameLoadedAfterRandomizingMenuItem.text"));
        } else {
            keepOrUnloadGameAfterRandomizingMenuItem.setText(bundle.getString("GUI.unloadGameAfterRandomizingMenuItem.text"));
        }
        settingsMenu.add(keepOrUnloadGameAfterRandomizingMenuItem);

        batchRandomizationMenuItem = new JMenuItem();
        batchRandomizationMenuItem.setText(bundle.getString("GUI.batchRandomizationMenuItem.text"));
        settingsMenu.add(batchRandomizationMenuItem);
    }

    private void loadROM() {
        romOpenChooser.setSelectedFile(null);
        int returnVal = romOpenChooser.showOpenDialog(mainPanel);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            final File fh = romOpenChooser.getSelectedFile();
            try {
                Utils.validateRomFile(fh);
            } catch (Utils.InvalidROMException e) {
                switch (e.getType()) {
                    case LENGTH:
                        JOptionPane.showMessageDialog(mainPanel,
                                String.format(bundle.getString("GUI.tooShortToBeARom"), fh.getName()));
                        return;
                    case ZIP_FILE:
                        JOptionPane.showMessageDialog(mainPanel,
                                String.format(bundle.getString("GUI.openedZIPfile"), fh.getName()));
                        return;
                    case RAR_FILE:
                        JOptionPane.showMessageDialog(mainPanel,
                                String.format(bundle.getString("GUI.openedRARfile"), fh.getName()));
                        return;
                    case IPS_FILE:
                        JOptionPane.showMessageDialog(mainPanel,
                                String.format(bundle.getString("GUI.openedIPSfile"), fh.getName()));
                        return;
                    case UNREADABLE:
                        JOptionPane.showMessageDialog(mainPanel,
                                String.format(bundle.getString("GUI.unreadableRom"), fh.getName()));
                        return;
                }
            }

            for (RomHandler.Factory rhf : checkHandlers) {
                if (rhf.isLoadable(fh.getAbsolutePath())) {
                    this.romHandler = rhf.create(RandomSource.instance());
                    if (!usedLauncher && this.romHandler instanceof Abstract3DSRomHandler) {
                        String message = bundle.getString("GUI.pleaseUseTheLauncher");
                        Object[] messages = {message};
                        JOptionPane.showMessageDialog(frame, messages);
                        this.romHandler = null;
                        return;
                    }
                    opDialog = new OperationDialog(bundle.getString("GUI.loadingText"), frame, true);
                    Thread t = new Thread(() -> {
                        boolean romLoaded = false;
                        SwingUtilities.invokeLater(() -> opDialog.setVisible(true));
                        try {
                            this.romHandler.loadRom(fh.getAbsolutePath());
                            if (gameUpdates.containsKey(this.romHandler.getROMCode())) {
                                this.romHandler.loadGameUpdate(gameUpdates.get(this.romHandler.getROMCode()));
                            }
                            romLoaded = true;
                        } catch (EncryptedROMException ex) {
                            JOptionPane.showMessageDialog(mainPanel,
                                    String.format(bundle.getString("GUI.encryptedRom"), fh.getAbsolutePath()));
                        } catch (Exception ex) {
                            attemptToLogException(ex, "GUI.loadFailed", "GUI.loadFailedNoLog", null, null);
                        }
                        final boolean loadSuccess = romLoaded;
                        SwingUtilities.invokeLater(() -> {
                            this.opDialog.setVisible(false);
                            this.initialState();
                            if (loadSuccess) {
                                this.romLoaded();
                            }
                        });
                    });
                    t.start();

                    return;
                }
            }
            JOptionPane.showMessageDialog(mainPanel,
                    String.format(bundle.getString("GUI.unsupportedRom"), fh.getName()));
        }
    }

    private void saveROM() {
        if (romHandler == null) {
            return; // none loaded
        }
        if (raceModeCheckBox.isSelected() && batchRandomizationSettings.isBatchRandomizationEnabled()) {
            JOptionPane.showMessageDialog(frame, bundle.getString("GUI.batchRandomizationRequirements"));
            return;
        }
        if (raceModeCheckBox.isSelected() && isTrainerSetting(TRAINER_UNCHANGED) && wpUnchangedRadioButton.isSelected()) {
            JOptionPane.showMessageDialog(frame, bundle.getString("GUI.raceModeRequirements"));
            return;
        }
        if (limitPokemonCheckBox.isSelected()
                && (this.currentRestrictions == null || this.currentRestrictions.nothingSelected())) {
            JOptionPane.showMessageDialog(frame, bundle.getString("GUI.pokeLimitNotChosen"));
            return;
        }
        SaveType outputType = askForSaveType();
        romSaveChooser.setSelectedFile(null);
        boolean allowed = false;
        File fh = null;
        if (batchRandomizationSettings.isBatchRandomizationEnabled() && outputType != SaveType.INVALID) {
            allowed = true;
        }
        else if (outputType == SaveType.FILE) {
            romSaveChooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
            int returnVal = romSaveChooser.showSaveDialog(frame);
            if (returnVal == JFileChooser.APPROVE_OPTION) {
                fh = romSaveChooser.getSelectedFile();
                // Fix or add extension
                List<String> extensions = new ArrayList<>(Arrays.asList("sgb", "gbc", "gba", "nds", "cxi"));
                extensions.remove(this.romHandler.getDefaultExtension());
                fh = FileFunctions.fixFilename(fh, this.romHandler.getDefaultExtension(), extensions);
                allowed = true;
                if (this.romHandler instanceof AbstractDSRomHandler || this.romHandler instanceof Abstract3DSRomHandler) {
                    String currentFN = this.romHandler.loadedFilename();
                    if (currentFN.equals(fh.getAbsolutePath())) {
                        JOptionPane.showMessageDialog(frame, bundle.getString("GUI.cantOverwriteDS"));
                        allowed = false;
                    }
                }
            }
        } else if (outputType == SaveType.DIRECTORY) {
            romSaveChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            int returnVal = romSaveChooser.showSaveDialog(frame);
            if (returnVal == JFileChooser.APPROVE_OPTION) {
                fh = romSaveChooser.getSelectedFile();
                allowed = true;
            }
        }

        if (allowed && fh != null) {
            saveRandomizedRom(outputType, fh);
        } else if (allowed && batchRandomizationSettings.isBatchRandomizationEnabled()) {
            int numberOfRandomizedROMs = batchRandomizationSettings.getNumberOfRandomizedROMs();
            int startingIndex = batchRandomizationSettings.getStartingIndex();
            int endingIndex = startingIndex + numberOfRandomizedROMs;
            final String progressTemplate = bundle.getString("GUI.batchRandomizationProgress");
            OperationDialog batchProgressDialog = new OperationDialog(String.format(progressTemplate, 0, numberOfRandomizedROMs), frame, true);
            SwingWorker swingWorker = new SwingWorker<Void, Void>() {
                int i;

                @Override
                protected Void doInBackground() {
                    frame.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                    SwingUtilities.invokeLater(() -> batchProgressDialog.setVisible(true));
                    for (i = startingIndex; i < endingIndex; i++) {
                        String fileName = batchRandomizationSettings.getOutputDirectory() +
                                File.separator +
                                batchRandomizationSettings.getFileNamePrefix() +
                                i;
                        if (outputType == SaveType.FILE) {
                            fileName += '.' + romHandler.getDefaultExtension();
                        }
                        File rom = new File(fileName);
                        if (outputType == SaveType.DIRECTORY) {
                            rom.mkdirs();
                        }
                        int currentRomNumber = i - startingIndex + 1;

                        SwingUtilities.invokeLater(
                                () -> batchProgressDialog.setLoadingLabelText(String.format(progressTemplate,
                                        currentRomNumber,
                                        numberOfRandomizedROMs))
                        );
                        saveRandomizedRom(outputType, rom);
                    }
                    return null;
                }

                @Override
                protected void done() {
                    super.done();
                    if (batchRandomizationSettings.shouldAutoAdvanceStartingIndex()) {
                        batchRandomizationSettings.setStartingIndex(i);
                        attemptWriteConfig();
                    }
                    SwingUtilities.invokeLater(() -> batchProgressDialog.setVisible(false));
                    JOptionPane.showMessageDialog(frame, bundle.getString("GUI.randomizationDone"));
                    if (unloadGameOnSuccess) {
                        romHandler = null;
                        initialState();
                    } else {
                        reinitializeRomHandler(false);
                    }
                    frame.setCursor(null);
                }
            };
            swingWorker.execute();
        }
    }

    private void saveRandomizedRom(SaveType outputType, File fh) {
        // Get a seed
        long seed = RandomSource.pickSeed();
        // Apply it
        RandomSource.seed(seed);
        presetMode = false;

        try {
            CustomNamesSet cns = FileFunctions.getCustomNames();
            performRandomization(fh.getAbsolutePath(), seed, cns, outputType == SaveType.DIRECTORY);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, bundle.getString("GUI.cantLoadCustomNames"));
        }
    }

    private void loadQS() {
        if (this.romHandler == null) {
            return;
        }
        qsOpenChooser.setSelectedFile(null);
        int returnVal = qsOpenChooser.showOpenDialog(frame);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            File fh = qsOpenChooser.getSelectedFile();
            try {
                FileInputStream fis = new FileInputStream(fh);
                Settings settings = Settings.read(fis);
                fis.close();

                SwingUtilities.invokeLater(() -> {
                    // load settings
                    initialState();
                    romLoaded();
                    Settings.TweakForROMFeedback feedback = settings.tweakForRom(this.romHandler);
                    if (feedback.isChangedStarter() && settings.getStartersMod() == Settings.StartersMod.CUSTOM) {
                        JOptionPane.showMessageDialog(frame, bundle.getString("GUI.starterUnavailable"));
                    }
                    this.restoreStateFromSettings(settings);

                    if (settings.isUpdatedFromOldVersion()) {
                        // show a warning dialog, but load it
                        JOptionPane.showMessageDialog(frame, bundle.getString("GUI.settingsFileOlder"));
                    }

                    JOptionPane.showMessageDialog(frame,
                            String.format(bundle.getString("GUI.settingsLoaded"), fh.getName()));
                });
            } catch (UnsupportedOperationException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, ex.getMessage());
            } catch (IllegalArgumentException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, bundle.getString("GUI.invalidSettingsFile"));
            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, bundle.getString("GUI.settingsLoadFailed"));
            }
        }
    }

    private void saveQS() {
        if (this.romHandler == null) {
            return;
        }
        qsSaveChooser.setSelectedFile(null);
        int returnVal = qsSaveChooser.showSaveDialog(frame);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            File fh = qsSaveChooser.getSelectedFile();
            // Fix or add extension
            fh = FileFunctions.fixFilename(fh, "rnqs");
            // Save now?
            try {
                FileOutputStream fos = new FileOutputStream(fh);
                getCurrentSettings().write(fos);
                fos.close();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, bundle.getString("GUI.settingsSaveFailed"));
            }
        }
    }

    private void performRandomization(final String filename, final long seed, CustomNamesSet customNames, boolean saveAsDirectory) {
        final Settings settings = createSettingsFromState(customNames);
        final boolean raceMode = settings.isRaceMode();
        final boolean batchRandomization = batchRandomizationSettings.isBatchRandomizationEnabled() && !presetMode;
        // Setup verbose log
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream log;
        try {
            log = new PrintStream(baos, false, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            log = new PrintStream(baos);
        }

        final PrintStream verboseLog = log;

        try {
            final AtomicInteger finishedCV = new AtomicInteger(0);
            opDialog = new OperationDialog(bundle.getString("GUI.savingText"), frame, true);
            Thread t = new Thread(() -> {
                SwingUtilities.invokeLater(() -> opDialog.setVisible(!batchRandomization));
                boolean succeededSave = false;
                try {
                    romHandler.setLog(verboseLog);
                    finishedCV.set(new Randomizer(settings, romHandler, bundle, saveAsDirectory).randomize(filename,
                            verboseLog, seed));
                    succeededSave = true;
                } catch (RandomizationException ex) {
                    attemptToLogException(ex, "GUI.saveFailedMessage",
                            "GUI.saveFailedMessageNoLog", true, settings.toString(), Long.toString(seed));
                    if (verboseLog != null) {
                        verboseLog.close();
                    }
                } catch (CannotWriteToLocationException ex) {
                    JOptionPane.showMessageDialog(mainPanel, String.format(bundle.getString("GUI.cannotWriteToLocation"), filename));
                    if (verboseLog != null) {
                        verboseLog.close();
                    }
                } catch (Exception ex) {
                    attemptToLogException(ex, "GUI.saveFailedIO", "GUI.saveFailedIONoLog", settings.toString(), Long.toString(seed));
                    if (verboseLog != null) {
                        verboseLog.close();
                    }
                }
                if (succeededSave) {
                    SwingUtilities.invokeLater(() -> {
                        opDialog.setVisible(false);
                        // Log?
                        verboseLog.close();
                        byte[] out = baos.toByteArray();

                        if (raceMode) {
                            JOptionPane.showMessageDialog(frame,
                                    String.format(bundle.getString("GUI.raceModeCheckValuePopup"),
                                            finishedCV.get()));
                        } else if (batchRandomization && batchRandomizationSettings.shouldGenerateLogFile()) {
                            try {
                                saveLogFile(filename, out);
                            } catch (IOException e) {
                                JOptionPane.showMessageDialog(frame,
                                        bundle.getString("GUI.logSaveFailed"));
                                return;
                            }
                        } else if (!batchRandomization) {
                            int response = JOptionPane.showConfirmDialog(frame,
                                    bundle.getString("GUI.saveLogDialog.text"),
                                    bundle.getString("GUI.saveLogDialog.title"),
                                    JOptionPane.YES_NO_OPTION);
                            if (response == JOptionPane.YES_OPTION) {
                                try {
                                    saveLogFile(filename, out);
                                } catch (IOException e) {
                                    JOptionPane.showMessageDialog(frame,
                                            bundle.getString("GUI.logSaveFailed"));
                                    return;
                                }
                                JOptionPane.showMessageDialog(frame,
                                        String.format(bundle.getString("GUI.logSaved"), filename));
                            }
                        }
                        if (presetMode) {
                            JOptionPane.showMessageDialog(frame,
                                    bundle.getString("GUI.randomizationDone"));
                            // Done
                            if (this.unloadGameOnSuccess) {
                                romHandler = null;
                                initialState();
                            } else {
                                reinitializeRomHandler(false);
                            }
                        } else if (!batchRandomization) {
                            // Compile a config string
                            try {
                                String configString = getCurrentSettings().toString();
                                // Show the preset maker
                                new PresetMakeDialog(frame, seed, configString);
                            } catch (IOException ex) {
                                JOptionPane.showMessageDialog(frame,
                                        bundle.getString("GUI.cantLoadCustomNames"));
                            }

                            // Done
                            if (this.unloadGameOnSuccess) {
                                romHandler = null;
                                initialState();
                            } else {
                                reinitializeRomHandler(false);
                            }
                        }
                    });
                } else {
                    SwingUtilities.invokeLater(() -> {
                        opDialog.setVisible(false);
                        romHandler = null;
                        initialState();
                    });
                }
            });
            t.start();
            if (batchRandomization) {
                t.join();
                reinitializeRomHandler(true);
            }
        } catch (Exception ex) {
            attemptToLogException(ex, "GUI.saveFailed", "GUI.saveFailedNoLog", settings.toString(), Long.toString(seed));
            if (verboseLog != null) {
                verboseLog.close();
            }
        }
    }

    private void saveLogFile(String filename, byte[] out) throws IOException {
        FileOutputStream fos = new FileOutputStream(filename + ".log");
        fos.write(0xEF);
        fos.write(0xBB);
        fos.write(0xBF);
        fos.write(out);
        fos.close();
    }

    private void presetLoader() {
        PresetLoadDialog pld = new PresetLoadDialog(this,frame);
        if (pld.isCompleted()) {
            // Apply it
            long seed = pld.getSeed();
            String config = pld.getConfigString();
            this.romHandler = pld.getROM();
            if (gameUpdates.containsKey(this.romHandler.getROMCode())) {
                this.romHandler.loadGameUpdate(gameUpdates.get(this.romHandler.getROMCode()));
            }
            this.romLoaded();
            Settings settings;
            try {
                settings = Settings.fromString(config);
                settings.tweakForRom(this.romHandler);
                this.restoreStateFromSettings(settings);
            } catch (UnsupportedEncodingException | IllegalArgumentException e) {
                // settings load failed
                e.printStackTrace();
                this.romHandler = null;
                initialState();
            }
            SaveType outputType = askForSaveType();
            romSaveChooser.setSelectedFile(null);
            boolean allowed = false;
            File fh = null;
            if (outputType == SaveType.FILE) {
                romSaveChooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
                int returnVal = romSaveChooser.showSaveDialog(frame);
                if (returnVal == JFileChooser.APPROVE_OPTION) {
                    fh = romSaveChooser.getSelectedFile();
                    // Fix or add extension
                    List<String> extensions = new ArrayList<>(Arrays.asList("sgb", "gbc", "gba", "nds", "cxi"));
                    extensions.remove(this.romHandler.getDefaultExtension());
                    fh = FileFunctions.fixFilename(fh, this.romHandler.getDefaultExtension(), extensions);
                    allowed = true;
                    if (this.romHandler instanceof AbstractDSRomHandler || this.romHandler instanceof Abstract3DSRomHandler) {
                        String currentFN = this.romHandler.loadedFilename();
                        if (currentFN.equals(fh.getAbsolutePath())) {
                            JOptionPane.showMessageDialog(frame, bundle.getString("GUI.cantOverwriteDS"));
                            allowed = false;
                        }
                    }
                } else {
                    this.romHandler = null;
                    initialState();
                }
            } else if (outputType == SaveType.DIRECTORY) {
                romSaveChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                int returnVal = romSaveChooser.showSaveDialog(frame);
                if (returnVal == JFileChooser.APPROVE_OPTION) {
                    fh = romSaveChooser.getSelectedFile();
                    allowed = true;
                } else {
                    this.romHandler = null;
                    initialState();
                }
            }

            if (allowed && fh != null) {
                // Apply the seed we were given
                RandomSource.seed(seed);
                presetMode = true;
                performRandomization(fh.getAbsolutePath(), seed, pld.getCustomNames(), outputType == SaveType.DIRECTORY);
            }
        }

    }


    private enum SaveType {
        FILE, DIRECTORY, INVALID
    }

    private SaveType askForSaveType() {
        SaveType saveType = SaveType.FILE;
        if (romHandler.hasGameUpdateLoaded()) {
            String text = bundle.getString("GUI.savingWithGameUpdate");
            String url = "https://github.com/Ajarmar/universal-pokemon-randomizer-zx/wiki/Randomizing-the-3DS-games#managing-game-updates";
            showMessageDialogWithLink(text, url);
            saveType = SaveType.DIRECTORY;
        } else if (romHandler.generationOfPokemon() == 6 || romHandler.generationOfPokemon() == 7) {
            Object[] options3DS = {"CXI", "LayeredFS"};
            String question = "Would you like to output your 3DS game as a CXI file or as a LayeredFS directory?";
            JLabel label = new JLabel("<html><a href=\"https://github.com/Ajarmar/universal-pokemon-randomizer-zx/wiki/Randomizing-the-3DS-games#changes-to-saving-a-rom-when-working-with-3ds-games\">For more information, click here.</a>");
            label.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    Desktop desktop = java.awt.Desktop.getDesktop();
                    try {
                        desktop.browse(new URI("https://github.com/Ajarmar/universal-pokemon-randomizer-zx/wiki/Randomizing-the-3DS-games#changes-to-saving-a-rom-when-working-with-3ds-games"));
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });
            label.setCursor(new java.awt.Cursor(Cursor.HAND_CURSOR));
            Object[] messages = {question,label};
            int returnVal3DS = JOptionPane.showOptionDialog(frame,
                    messages,
                    "3DS Output Choice",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options3DS,
                    null);
            if (returnVal3DS < 0) {
                saveType = SaveType.INVALID;
            } else {
                saveType = SaveType.values()[returnVal3DS];
            }
        }
        return saveType;
    }

    private void applyGameUpdateMenuItemActionPerformed() {

        if (romHandler == null) return;

        gameUpdateChooser.setSelectedFile(null);
        gameUpdateChooser.setFileFilter(new GameUpdateFilter());
        int returnVal = gameUpdateChooser.showOpenDialog(frame);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            File fh = gameUpdateChooser.getSelectedFile();

            // On the 3DS, the update has the same title ID as the base game, save for the 8th character,
            // which is 'E' instead of '0'. We can use this to detect if the update matches the game.
            String actualUpdateTitleId = Abstract3DSRomHandler.getTitleIdFromFile(fh.getAbsolutePath());
            if (actualUpdateTitleId == null) {
                // Error: couldn't find a title ID in the update
                JOptionPane.showMessageDialog(frame, String.format(bundle.getString("GUI.invalidGameUpdate"), fh.getName()));
                return;
            }
            Abstract3DSRomHandler ctrRomHandler = (Abstract3DSRomHandler) romHandler;
            String baseGameTitleId = ctrRomHandler.getTitleIdFromLoadedROM();
            char[] baseGameTitleIdChars = baseGameTitleId.toCharArray();
            baseGameTitleIdChars[7] = 'E';
            String expectedUpdateTitleId = String.valueOf(baseGameTitleIdChars);
            if (actualUpdateTitleId.equals(expectedUpdateTitleId)) {
                try {
                    romHandler.loadGameUpdate(fh.getAbsolutePath());
                } catch (EncryptedROMException ex) {
                    JOptionPane.showMessageDialog(mainPanel,
                            String.format(bundle.getString("GUI.encryptedRom"), fh.getAbsolutePath()));
                    return;
                }
                gameUpdates.put(romHandler.getROMCode(), fh.getAbsolutePath());
                attemptWriteConfig();
                removeGameUpdateMenuItem.setVisible(true);
                setRomNameLabel();
                String text = String.format(bundle.getString("GUI.gameUpdateApplied"), romHandler.getROMName());
                String url = "https://github.com/Ajarmar/universal-pokemon-randomizer-zx/wiki/Randomizing-the-3DS-games#3ds-game-updates";
                showMessageDialogWithLink(text, url);
            } else {
                // Error: update is not for the correct game
                JOptionPane.showMessageDialog(frame, String.format(bundle.getString("GUI.nonMatchingGameUpdate"), fh.getName(), romHandler.getROMName()));
            }
        }
    }

    private void removeGameUpdateMenuItemActionPerformed() {

        if (romHandler == null) return;

        gameUpdates.remove(romHandler.getROMCode());
        attemptWriteConfig();
        romHandler.removeGameUpdate();
        removeGameUpdateMenuItem.setVisible(false);
        setRomNameLabel();
    }

    private void loadGetSettingsMenuItemActionPerformed() {

        if (romHandler == null) return;

        String currentSettingsString = "Current Settings String:";
        JTextField currentSettingsStringField = new JTextField();
        currentSettingsStringField.setEditable(false);
        try {
            String theSettingsString = Version.VERSION + getCurrentSettings().toString();
            currentSettingsStringField.setColumns(Settings.LENGTH_OF_SETTINGS_DATA * 2);
            currentSettingsStringField.setText(theSettingsString);
        } catch (IOException e) {
            e.printStackTrace();
        }
        String loadSettingsString = "Load Settings String:";
        JTextField loadSettingsStringField = new JTextField();
        Object[] messages = {currentSettingsString,currentSettingsStringField,loadSettingsString,loadSettingsStringField};
        Object[] options = {"Load","Cancel"};
        int choice = JOptionPane.showOptionDialog(
                frame,
                messages,
                "Get/Load Settings String",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                null
        );
        if (choice == 0) {
            String configString = loadSettingsStringField.getText().trim();
            if (configString.length() > 0) {
                if (configString.length() < 3) {
                    JOptionPane.showMessageDialog(frame,bundle.getString("GUI.invalidSettingsString"));
                } else {
                    try {
                        int settingsStringVersionNumber = Integer.parseInt(configString.substring(0, 3));
                        if (settingsStringVersionNumber < Version.VERSION) {
                            JOptionPane.showMessageDialog(frame,bundle.getString("GUI.settingsStringOlder"));
                            String updatedSettingsString = new SettingsUpdater().update(settingsStringVersionNumber, configString.substring(3));
                            Settings settings = Settings.fromString(updatedSettingsString);
                            settings.tweakForRom(this.romHandler);
                            restoreStateFromSettings(settings);
                            JOptionPane.showMessageDialog(frame,bundle.getString("GUI.settingsStringLoaded"));
                        } else if (settingsStringVersionNumber > Version.VERSION) {
                            JOptionPane.showMessageDialog(frame,bundle.getString("GUI.settingsStringTooNew"));
                        } else {
                            Settings settings = Settings.fromString(configString.substring(3));
                            settings.tweakForRom(this.romHandler);
                            restoreStateFromSettings(settings);
                            JOptionPane.showMessageDialog(frame,bundle.getString("GUI.settingsStringLoaded"));
                        }
                    } catch (UnsupportedEncodingException | IllegalArgumentException ex) {
                        JOptionPane.showMessageDialog(frame,bundle.getString("GUI.invalidSettingsString"));
                    }
                }

            }
        }
    }

    private void keepOrUnloadGameAfterRandomizingMenuItemActionPerformed() {
        this.unloadGameOnSuccess = !this.unloadGameOnSuccess;
        if (this.unloadGameOnSuccess) {
            JOptionPane.showMessageDialog(frame, bundle.getString("GUI.unloadGameAfterRandomizing"));
            keepOrUnloadGameAfterRandomizingMenuItem.setText(bundle.getString("GUI.keepGameLoadedAfterRandomizingMenuItem.text"));
        } else {
            JOptionPane.showMessageDialog(frame, bundle.getString("GUI.keepGameLoadedAfterRandomizing"));
            keepOrUnloadGameAfterRandomizingMenuItem.setText(bundle.getString("GUI.unloadGameAfterRandomizingMenuItem.text"));
        }
        attemptWriteConfig();
    }

    private void showMessageDialogWithLink(String text, String url) {
        JLabel label = new JLabel("<html><a href=\"" + url + "\">For more information, click here.</a>");
        label.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Desktop desktop = java.awt.Desktop.getDesktop();
                try {
                    desktop.browse(new URI(url));
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        label.setCursor(new java.awt.Cursor(Cursor.HAND_CURSOR));
        Object[] messages = {text,label};
        JOptionPane.showMessageDialog(frame, messages);
    }

    private void batchRandomizationSettingsDialog() {
        BatchRandomizationSettingsDialog dlg = new BatchRandomizationSettingsDialog(frame, batchRandomizationSettings);
        batchRandomizationSettings = dlg.getCurrentSettings();
        attemptWriteConfig();
    }

    // This is only intended to be used with the "Keep Game Loaded After Randomizing" setting or between randomization
    // iterations when batch randomization is enabled. It assumes that the game has already been loaded once, and we just need
    // to reload the same game to reinitialize the RomHandler. Don't use this for other purposes unless you know what
    // you're doing.
    private void reinitializeRomHandler(boolean batchRandomization) {
        String currentFN = this.romHandler.loadedFilename();
        for (RomHandler.Factory rhf : checkHandlers) {
            if (rhf.isLoadable(currentFN)) {
                this.romHandler = rhf.create(RandomSource.instance());
                opDialog = new OperationDialog(bundle.getString("GUI.loadingText"), frame, true);
                Thread t = new Thread(() -> {
                    SwingUtilities.invokeLater(() -> opDialog.setVisible(!batchRandomization));
                    try {
                        this.romHandler.loadRom(currentFN);
                        if (gameUpdates.containsKey(this.romHandler.getROMCode())) {
                            this.romHandler.loadGameUpdate(gameUpdates.get(this.romHandler.getROMCode()));
                        }
                    } catch (Exception ex) {
                        attemptToLogException(ex, "GUI.loadFailed", "GUI.loadFailedNoLog", null, null);
                    }
                    SwingUtilities.invokeLater(() -> {
                        this.opDialog.setVisible(false);
                    });
                });
                t.start();
                if (batchRandomization) {
                    try {
                        t.join();
                    } catch(InterruptedException ex) {
                        attemptToLogException(ex, "GUI.loadFailed", "GUI.loadFailedNoLog", null, null);
                    }
                }
                return;
            }
        }
    }

    private void restoreStateFromSettings(Settings settings) {

        limitPokemonCheckBox.setSelected(settings.isLimitPokemon());
        currentRestrictions = settings.getCurrentRestrictions();
        if (currentRestrictions != null) {
            currentRestrictions.limitToGen(romHandler.generationOfPokemon());
        }
        noIrregularAltFormesCheckBox.setSelected(settings.isBanIrregularAltFormes());
        raceModeCheckBox.setSelected(settings.isRaceMode());
        genExportLevelCapsCheckBox.setSelected(settings.isExportLevelCaps());
        selectOptionValue(genIntroModComboBox, settings.getIntroPokemonMod().ordinal());
        int customIntroIdx = settings.getCustomIntroPokemon();
        if (customIntroIdx >= 0 && customIntroIdx < genIntroCustomComboBox.getItemCount()) {
            genIntroCustomComboBox.setSelectedIndex(customIntroIdx);
        } else if (genIntroCustomComboBox.getItemCount() > 0) {
            genIntroCustomComboBox.setSelectedIndex(0);
        }

        peChangeImpossibleEvosCheckBox.setSelected(settings.isChangeImpossibleEvolutions());
        mdUpdateMovesCheckBox.setSelected(settings.isUpdateMoves());
        mdUpdateComboBox.setSelectedIndex(Math.max(0,settings.getUpdateMovesToGeneration() - (romHandler.generationOfPokemon()+1)));
        tpRandomizeTrainerNamesCheckBox.setSelected(settings.isRandomizeTrainerNames());
        tpRandomizeTrainerClassNamesCheckBox.setSelected(settings.isRandomizeTrainerClassNames());
        ptIsDualTypeCheckBox.setSelected(settings.isDualTypeOnly());

        pbsRandomRadioButton.setSelected(settings.getBaseStatisticsMod() == Settings.BaseStatisticsMod.RANDOM);
        pbsShuffleRadioButton.setSelected(settings.getBaseStatisticsMod() == Settings.BaseStatisticsMod.SHUFFLE);
        pbsUnchangedRadioButton.setSelected(settings.getBaseStatisticsMod() == Settings.BaseStatisticsMod.UNCHANGED);
        pbsFollowEvolutionsCheckBox.setSelected(settings.isBaseStatsFollowEvolutions());
        pbsUpdateBaseStatsCheckBox.setSelected(settings.isUpdateBaseStats());
        pbsUpdateComboBox.setSelectedIndex(Math.max(0,settings.getUpdateBaseStatsToGeneration() - (Math.max(6,romHandler.generationOfPokemon()+1))));
        pbsStandardizeEXPCurvesCheckBox.setSelected(settings.isStandardizeEXPCurves());
        pbsLegendariesSlowRadioButton.setSelected(settings.getExpCurveMod() == Settings.ExpCurveMod.LEGENDARIES);
        pbsStrongLegendariesSlowRadioButton.setSelected(settings.getExpCurveMod() == Settings.ExpCurveMod.STRONG_LEGENDARIES);
        pbsAllMediumFastRadioButton.setSelected(settings.getExpCurveMod() == Settings.ExpCurveMod.ALL);
        ExpCurve[] expCurves = getEXPCurvesForGeneration(romHandler.generationOfPokemon());
        int index = 0;
        for (int i = 0; i < expCurves.length; i++) {
            if (expCurves[i] == settings.getSelectedEXPCurve()) {
                index = i;
            }
        }
        pbsEXPCurveComboBox.setSelectedIndex(index);
        pbsFollowMegaEvosCheckBox.setSelected(settings.isBaseStatsFollowMegaEvolutions());
        pbsAssignEvoStatsRandomlyCheckBox.setSelected(settings.isAssignEvoStatsRandomly());

        paUnchangedRadioButton.setSelected(settings.getAbilitiesMod() == Settings.AbilitiesMod.UNCHANGED);
        paRandomRadioButton.setSelected(settings.getAbilitiesMod() == Settings.AbilitiesMod.RANDOMIZE);
        paAllowWonderGuardCheckBox.setSelected(settings.isAllowWonderGuard());
        paFollowEvolutionsCheckBox.setSelected(settings.isAbilitiesFollowEvolutions());
        paTrappingAbilitiesCheckBox.setSelected(settings.isBanTrappingAbilities());
        paNegativeAbilitiesCheckBox.setSelected(settings.isBanNegativeAbilities());
        paBadAbilitiesCheckBox.setSelected(settings.isBanBadAbilities());
        paFollowMegaEvosCheckBox.setSelected(settings.isAbilitiesFollowMegaEvolutions());
        paWeighDuplicatesTogetherCheckBox.setSelected(settings.isWeighDuplicateAbilitiesTogether());
        paEnsureTwoAbilitiesCheckbox.setSelected(settings.isEnsureTwoAbilities());

        ptRandomFollowEvolutionsRadioButton.setSelected(settings.getTypesMod() == Settings.TypesMod.RANDOM_FOLLOW_EVOLUTIONS);
        ptRandomCompletelyRadioButton.setSelected(settings.getTypesMod() == Settings.TypesMod.COMPLETELY_RANDOM);
        ptUnchangedRadioButton.setSelected(settings.getTypesMod() == Settings.TypesMod.UNCHANGED);
        ptFollowMegaEvosCheckBox.setSelected(settings.isTypesFollowMegaEvolutions());
        pmsNoGameBreakingMovesCheckBox.setSelected(settings.doBlockBrokenMoves());

        peMakeEvolutionsEasierCheckBox.setSelected(settings.isMakeEvolutionsEasier());
        peRemoveTimeBasedEvolutionsCheckBox.setSelected(settings.isRemoveTimeBasedEvolutions());

        spCustomRadioButton.setSelected(settings.getStartersMod() == Settings.StartersMod.CUSTOM);
        spRandomCompletelyRadioButton.setSelected(settings.getStartersMod() == Settings.StartersMod.COMPLETELY_RANDOM);
        spUnchangedRadioButton.setSelected(settings.getStartersMod() == Settings.StartersMod.UNCHANGED);
        spRandomTwoEvosRadioButton.setSelected(settings.getStartersMod() == Settings.StartersMod.RANDOM_WITH_TWO_EVOLUTIONS);
        spSameTypeBaseRadioButton.setSelected(settings.getStartersMod() == Settings.StartersMod.RANDOM_SAME_TYPE_BASE);
        spTriangleRadioButton.setSelected(settings.getStartersMod() == Settings.StartersMod.RANDOM_TRIANGLE);
        spNoEvoRadioButton.setSelected(settings.getStartersMod() == Settings.StartersMod.RANDOM_NO_EVOLUTIONS);
        selectOptionValue(spSameTypeComboBox, settings.getStarterSameTypeOrdinal());
        int[] filterTypes = settings.getStarterFilterType();
        int[] filterGens = settings.getStarterFilterGen();
        int[] filterEvos = settings.getStarterFilterEvo();
        for (int i = 0; i < 3; i++) {
            selectOptionValue(spFilterTypeCombos[i], filterTypes[i]);
            selectOptionValue(spFilterGenCombos[i], filterGens[i]);
            selectOptionValue(spFilterEvoCombos[i], filterEvos[i]);
        }
        spRandomizeStarterHeldItemsCheckBox.setSelected(settings.isRandomizeStartersHeldItems());
        spBanBadItemsCheckBox.setSelected(settings.isBanBadRandomStarterHeldItems());
        spAllowAltFormesCheckBox.setSelected(settings.isAllowStarterAltFormes());

        int[] customStarters = settings.getCustomStarters();
        spComboBox1.setSelectedIndex(Math.max(0, Math.min(customStarters[0] - 1, spComboBox1.getItemCount() - 1)));
        spComboBox2.setSelectedIndex(Math.max(0, Math.min(customStarters[1] - 1, spComboBox2.getItemCount() - 1)));
        spComboBox3.setSelectedIndex(Math.max(0, Math.min(customStarters[2] - 1, spComboBox3.getItemCount() - 1)));

        peUnchangedRadioButton.setSelected(settings.getEvolutionsMod() == Settings.EvolutionsMod.UNCHANGED);
        peRandomRadioButton.setSelected(settings.getEvolutionsMod() == Settings.EvolutionsMod.RANDOM);
        peRandomEveryLevelRadioButton.setSelected(settings.getEvolutionsMod() == Settings.EvolutionsMod.RANDOM_EVERY_LEVEL);
        peSimilarStrengthCheckBox.setSelected(settings.isEvosSimilarStrength());
        peSameTypingCheckBox.setSelected(settings.isEvosSameTyping());
        peLimitEvolutionsToThreeCheckBox.setSelected(settings.isEvosMaxThreeStages());
        peForceChangeCheckBox.setSelected(settings.isEvosForceChange());
        peAllowAltFormesCheckBox.setSelected(settings.isEvosAllowAltFormes());

        mdRandomizeMoveAccuracyCheckBox.setSelected(settings.isRandomizeMoveAccuracies());
        mdRandomizeMoveCategoryCheckBox.setSelected(settings.isRandomizeMoveCategory());
        mdRandomizeMovePowerCheckBox.setSelected(settings.isRandomizeMovePowers());
        mdRandomizeMovePPCheckBox.setSelected(settings.isRandomizeMovePPs());
        mdRandomizeMoveTypesCheckBox.setSelected(settings.isRandomizeMoveTypes());

        pmsRandomCompletelyRadioButton.setSelected(settings.getMovesetsMod() == Settings.MovesetsMod.COMPLETELY_RANDOM);
        pmsRandomPreferringSameTypeRadioButton.setSelected(settings.getMovesetsMod() == Settings.MovesetsMod.RANDOM_PREFER_SAME_TYPE);
        pmsUnchangedRadioButton.setSelected(settings.getMovesetsMod() == Settings.MovesetsMod.UNCHANGED);
        pmsMetronomeOnlyModeRadioButton.setSelected(settings.getMovesetsMod() == Settings.MovesetsMod.METRONOME_ONLY);
        pmsGuaranteedLevel1MovesCheckBox.setSelected(settings.isStartWithGuaranteedMoves());
        pmsGuaranteedLevel1MovesSlider.setValue(settings.getGuaranteedMoveCount());
        pmsReorderDamagingMovesCheckBox.setSelected(settings.isReorderDamagingMoves());
        pmsForceGoodDamagingCheckBox.setSelected(settings.isMovesetsForceGoodDamaging());
        pmsForceGoodDamagingSlider.setValue(settings.getMovesetsGoodDamagingPercent());
        pmsNoGameBreakingMovesCheckBox.setSelected(settings.isBlockBrokenMovesetMoves());
        pmsEvolutionMovesCheckBox.setSelected(settings.isEvolutionMovesForAll());
        pmsEarlyGameMoveSafetyCheckBox.setSelected(settings.isEarlyGameMoveSafety());

        tpSimilarStrengthCheckBox.setSelected(settings.isTrainersUsePokemonOfSimilarStrength());
        tpComboBox.setSelectedItem(trainerSettings.get(settings.getTrainersMod().ordinal()));
        tpRivalCarriesStarterCheckBox.setSelected(settings.isRivalCarriesStarterThroughout());
        tpWeightTypesCheckBox.setSelected(settings.isTrainersMatchTypingDistribution());
        tpDontUseLegendariesCheckBox.setSelected(settings.isTrainersBlockLegendaries());
        tpNoEarlyWonderGuardCheckBox.setSelected(settings.isTrainersBlockEarlyWonderGuard());
        tpForceFullyEvolvedAtCheckBox.setSelected(settings.isTrainersForceFullyEvolved());
        tpForceFullyEvolvedAtSlider.setValue(settings.getTrainersForceFullyEvolvedLevel());
        tpPercentageLevelModifierCheckBox.setSelected(settings.isTrainersLevelModified());
        tpPercentageLevelModifierSlider.setValue(settings.getTrainersLevelModifier());
        tpEliteFourUniquePokemonCheckBox.setSelected(settings.getEliteFourUniquePokemonNumber() > 0);
        tpEliteFourUniquePokemonSpinner.setValue(settings.getEliteFourUniquePokemonNumber() > 0 ? settings.getEliteFourUniquePokemonNumber() : 1);
        tpAllowAlternateFormesCheckBox.setSelected(settings.isAllowTrainerAlternateFormes());
        tpSwapMegaEvosCheckBox.setSelected(settings.isSwapTrainerMegaEvos());
        tpDoubleBattleModeCheckBox.setSelected(settings.isDoubleBattleMode());
        tpBossTrainersCheckBox.setSelected(settings.getAdditionalBossTrainerPokemon() > 0);
        tpBossTrainersSpinner.setValue(settings.getAdditionalBossTrainerPokemon() > 0 ? settings.getAdditionalBossTrainerPokemon() : 1);
        tpImportantTrainersCheckBox.setSelected(settings.getAdditionalImportantTrainerPokemon() > 0);
        tpImportantTrainersSpinner.setValue(settings.getAdditionalImportantTrainerPokemon() > 0 ? settings.getAdditionalImportantTrainerPokemon() : 1);
        tpRegularTrainersCheckBox.setSelected(settings.getAdditionalRegularTrainerPokemon() > 0);
        tpRegularTrainersSpinner.setValue(settings.getAdditionalRegularTrainerPokemon() > 0 ? settings.getAdditionalRegularTrainerPokemon() : 1);
        tpBossTrainersItemsCheckBox.setSelected(settings.isRandomizeHeldItemsForBossTrainerPokemon());
        tpImportantTrainersItemsCheckBox.setSelected(settings.isRandomizeHeldItemsForImportantTrainerPokemon());
        tpRegularTrainersItemsCheckBox.setSelected(settings.isRandomizeHeldItemsForRegularTrainerPokemon());
        tpConsumableItemsOnlyCheckBox.setSelected(settings.isConsumableItemsOnlyForTrainers());
        tpSensibleItemsCheckBox.setSelected(settings.isSensibleItemsOnlyForTrainers());
        tpHighestLevelGetsItemCheckBox.setSelected(settings.isHighestLevelGetsItemsForTrainers());

        tpRandomShinyTrainerPokemonCheckBox.setSelected(settings.isShinyChance());
        tpBetterMovesetsCheckBox.setSelected(settings.isBetterTrainerMovesets());
        tpKeepLegendariesSeparateCheckBox.setSelected(settings.isTrainersKeepLegendariesSeparate());
        selectOptionValue(tpEvoStageComboBox, settings.getTrainerEvolutionStageMod().ordinal());

        totpUnchangedRadioButton.setSelected(settings.getTotemPokemonMod() == Settings.TotemPokemonMod.UNCHANGED);
        totpRandomRadioButton.setSelected(settings.getTotemPokemonMod() == Settings.TotemPokemonMod.RANDOM);
        totpRandomSimilarStrengthRadioButton.setSelected(settings.getTotemPokemonMod() == Settings.TotemPokemonMod.SIMILAR_STRENGTH);
        totpAllyUnchangedRadioButton.setSelected(settings.getAllyPokemonMod() == Settings.AllyPokemonMod.UNCHANGED);
        totpAllyRandomRadioButton.setSelected(settings.getAllyPokemonMod() == Settings.AllyPokemonMod.RANDOM);
        totpAllyRandomSimilarStrengthRadioButton.setSelected(settings.getAllyPokemonMod() == Settings.AllyPokemonMod.SIMILAR_STRENGTH);
        totpAuraUnchangedRadioButton.setSelected(settings.getAuraMod() == Settings.AuraMod.UNCHANGED);
        totpAuraRandomRadioButton.setSelected(settings.getAuraMod() == Settings.AuraMod.RANDOM);
        totpAuraRandomSameStrengthRadioButton.setSelected(settings.getAuraMod() == Settings.AuraMod.SAME_STRENGTH);
        totpRandomizeHeldItemsCheckBox.setSelected(settings.isRandomizeTotemHeldItems());
        totpAllowAltFormesCheckBox.setSelected(settings.isAllowTotemAltFormes());
        totpKeepLegendariesSeparateCheckBox.setSelected(settings.isTotemsKeepLegendariesSeparate());
        selectOptionValue(totpEvoStageComboBox, settings.getTotemEvolutionStageMod().ordinal());
        totpPercentageLevelModifierCheckBox.setSelected(settings.isTotemLevelsModified());
        totpPercentageLevelModifierSlider.setValue(settings.getTotemLevelModifier());

        wpARCatchEmAllModeRadioButton
                .setSelected(settings.getWildPokemonRestrictionMod() == Settings.WildPokemonRestrictionMod.CATCH_EM_ALL);
        wpArea1To1RadioButton.setSelected(settings.getWildPokemonMod() == Settings.WildPokemonMod.AREA_MAPPING);
        wpARNoneRadioButton.setSelected(settings.getWildPokemonRestrictionMod() == Settings.WildPokemonRestrictionMod.NONE);
        wpARTypeThemeAreasRadioButton
                .setSelected(settings.getWildPokemonRestrictionMod() == Settings.WildPokemonRestrictionMod.TYPE_THEME_AREAS);
        wpGlobal1To1RadioButton.setSelected(settings.getWildPokemonMod() == Settings.WildPokemonMod.GLOBAL_MAPPING);
        wpRandomRadioButton.setSelected(settings.getWildPokemonMod() == Settings.WildPokemonMod.RANDOM);
        wpUnchangedRadioButton.setSelected(settings.getWildPokemonMod() == Settings.WildPokemonMod.UNCHANGED);
        wpUseTimeBasedEncountersCheckBox.setSelected(settings.isUseTimeBasedEncounters());

        wpSetMinimumCatchRateCheckBox.setSelected(settings.isUseMinimumCatchRate());
        wpSetMinimumCatchRateSlider.setValue(settings.getMinimumCatchRateLevel());
        wpDontUseLegendariesCheckBox.setSelected(settings.isBlockWildLegendaries());
        wpARSimilarStrengthRadioButton
                .setSelected(settings.getWildPokemonRestrictionMod() == Settings.WildPokemonRestrictionMod.SIMILAR_STRENGTH);
        wpRandomizeHeldItemsCheckBox.setSelected(settings.isRandomizeWildPokemonHeldItems());
        wpBanBadItemsCheckBox.setSelected(settings.isBanBadRandomWildPokemonHeldItems());
        wpBalanceShakingGrassPokemonCheckBox.setSelected(settings.isBalanceShakingGrass());
        wpPercentageLevelModifierCheckBox.setSelected(settings.isWildLevelsModified());
        wpPercentageLevelModifierSlider.setValue(settings.getWildLevelModifier());
        wpAllowAltFormesCheckBox.setSelected(settings.isAllowWildAltFormes());
        wpKeepLegendariesSeparateCheckBox.setSelected(settings.isWildKeepLegendariesSeparate());
        selectOptionValue(wpEvoStageComboBox, settings.getWildEvolutionStageMod().ordinal());

        stpUnchangedRadioButton.setSelected(settings.getStaticPokemonMod() == Settings.StaticPokemonMod.UNCHANGED);
        stpSwapLegendariesSwapStandardsRadioButton.setSelected(settings.getStaticPokemonMod() == Settings.StaticPokemonMod.RANDOM_MATCHING);
        stpRandomCompletelyRadioButton
                .setSelected(settings.getStaticPokemonMod() == Settings.StaticPokemonMod.COMPLETELY_RANDOM);
        stpRandomSimilarStrengthRadioButton
                .setSelected(settings.getStaticPokemonMod() == Settings.StaticPokemonMod.SIMILAR_STRENGTH);
        stpLimitMainGameLegendariesCheckBox.setSelected(settings.isLimitMainGameLegendaries());
        stpRandomize600BSTCheckBox.setSelected(settings.isLimit600());
        stpAllowAltFormesCheckBox.setSelected(settings.isAllowStaticAltFormes());
        stpSwapMegaEvosCheckBox.setSelected(settings.isSwapStaticMegaEvos());
        stpPercentageLevelModifierCheckBox.setSelected(settings.isStaticLevelModified());
        stpPercentageLevelModifierSlider.setValue(settings.getStaticLevelModifier());
        stpFixMusicCheckBox.setSelected(settings.isCorrectStaticMusic());

        thcRandomCompletelyRadioButton
                .setSelected(settings.getTmsHmsCompatibilityMod() == Settings.TMsHMsCompatibilityMod.COMPLETELY_RANDOM);
        thcRandomPreferSameTypeRadioButton
                .setSelected(settings.getTmsHmsCompatibilityMod() == Settings.TMsHMsCompatibilityMod.RANDOM_PREFER_TYPE);
        thcUnchangedRadioButton
                .setSelected(settings.getTmsHmsCompatibilityMod() == Settings.TMsHMsCompatibilityMod.UNCHANGED);
        tmRandomRadioButton.setSelected(settings.getTmsMod() == Settings.TMsMod.RANDOM);
        tmUnchangedRadioButton.setSelected(settings.getTmsMod() == Settings.TMsMod.UNCHANGED);
        tmLevelupMoveSanityCheckBox.setSelected(settings.isTmLevelUpMoveSanity());
        tmKeepFieldMoveTMsCheckBox.setSelected(settings.isKeepFieldMoveTMs());
        thcFullCompatibilityRadioButton.setSelected(settings.getTmsHmsCompatibilityMod() == Settings.TMsHMsCompatibilityMod.FULL);
        tmFullHMCompatibilityCheckBox.setSelected(settings.isFullHMCompat());
        tmForceGoodDamagingCheckBox.setSelected(settings.isTmsForceGoodDamaging());
        tmForceGoodDamagingSlider.setValue(settings.getTmsGoodDamagingPercent());
        tmNoGameBreakingMovesCheckBox.setSelected(settings.isBlockBrokenTMMoves());
        tmFollowEvolutionsCheckBox.setSelected(settings.isTmsFollowEvolutions());

        mtcRandomCompletelyRadioButton
                .setSelected(settings.getMoveTutorsCompatibilityMod() == Settings.MoveTutorsCompatibilityMod.COMPLETELY_RANDOM);
        mtcRandomPreferSameTypeRadioButton
                .setSelected(settings.getMoveTutorsCompatibilityMod() == Settings.MoveTutorsCompatibilityMod.RANDOM_PREFER_TYPE);
        mtcUnchangedRadioButton
                .setSelected(settings.getMoveTutorsCompatibilityMod() == Settings.MoveTutorsCompatibilityMod.UNCHANGED);
        mtRandomRadioButton.setSelected(settings.getMoveTutorMovesMod() == Settings.MoveTutorMovesMod.RANDOM);
        mtUnchangedRadioButton.setSelected(settings.getMoveTutorMovesMod() == Settings.MoveTutorMovesMod.UNCHANGED);
        mtLevelupMoveSanityCheckBox.setSelected(settings.isTutorLevelUpMoveSanity());
        mtKeepFieldMoveTutorsCheckBox.setSelected(settings.isKeepFieldMoveTutors());
        mtcFullCompatibilityRadioButton
                .setSelected(settings.getMoveTutorsCompatibilityMod() == Settings.MoveTutorsCompatibilityMod.FULL);
        mtForceGoodDamagingCheckBox.setSelected(settings.isTutorsForceGoodDamaging());
        mtForceGoodDamagingSlider.setValue(settings.getTutorsGoodDamagingPercent());
        mtNoGameBreakingMovesCheckBox.setSelected(settings.isBlockBrokenTutorMoves());
        mtFollowEvolutionsCheckBox.setSelected(settings.isTutorFollowEvolutions());

        igtRandomizeBothRequestedGivenRadioButton
                .setSelected(settings.getInGameTradesMod() == Settings.InGameTradesMod.RANDOMIZE_GIVEN_AND_REQUESTED);
        igtRandomizeGivenPokemonOnlyRadioButton.setSelected(settings.getInGameTradesMod() == Settings.InGameTradesMod.RANDOMIZE_GIVEN);
        igtRandomizeItemsCheckBox.setSelected(settings.isRandomizeInGameTradesItems());
        igtRandomizeIVsCheckBox.setSelected(settings.isRandomizeInGameTradesIVs());
        igtRandomizeNicknamesCheckBox.setSelected(settings.isRandomizeInGameTradesNicknames());
        igtRandomizeOTsCheckBox.setSelected(settings.isRandomizeInGameTradesOTs());
        igtUnchangedRadioButton.setSelected(settings.getInGameTradesMod() == Settings.InGameTradesMod.UNCHANGED);

        fiRandomRadioButton.setSelected(settings.getFieldItemsMod() == Settings.FieldItemsMod.RANDOM);
        fiRandomEvenDistributionRadioButton.setSelected(settings.getFieldItemsMod() == Settings.FieldItemsMod.RANDOM_EVEN);
        fiShuffleRadioButton.setSelected(settings.getFieldItemsMod() == Settings.FieldItemsMod.SHUFFLE);
        fiUnchangedRadioButton.setSelected(settings.getFieldItemsMod() == Settings.FieldItemsMod.UNCHANGED);
        fiBanBadItemsCheckBox.setSelected(settings.isBanBadRandomFieldItems());

        shRandomRadioButton.setSelected(settings.getShopItemsMod() == Settings.ShopItemsMod.RANDOM);
        shShuffleRadioButton.setSelected(settings.getShopItemsMod() == Settings.ShopItemsMod.SHUFFLE);
        shUnchangedRadioButton.setSelected(settings.getShopItemsMod() == Settings.ShopItemsMod.UNCHANGED);
        shBanBadItemsCheckBox.setSelected(settings.isBanBadRandomShopItems());
        shBanRegularShopItemsCheckBox.setSelected(settings.isBanRegularShopItems());
        shBanOverpoweredShopItemsCheckBox.setSelected(settings.isBanOPShopItems());
        shBalanceShopItemPricesCheckBox.setSelected(settings.isBalanceShopPrices());
        shGuaranteeEvolutionItemsCheckBox.setSelected(settings.isGuaranteeEvolutionItems());
        shGuaranteeXItemsCheckBox.setSelected(settings.isGuaranteeXItems());
        shGuaranteeTMItemsCheckBox.setSelected(settings.isGuaranteeTMItems());

        puUnchangedRadioButton.setSelected(settings.getPickupItemsMod() == Settings.PickupItemsMod.UNCHANGED);
        puRandomRadioButton.setSelected(settings.getPickupItemsMod() == Settings.PickupItemsMod.RANDOM);
        puBanBadItemsCheckBox.setSelected(settings.isBanBadRandomPickupItems());

        int mtsSelected = settings.getCurrentMiscTweaks();
        int mtCount = MiscTweak.allTweaks.size();

        for (int mti = 0; mti < mtCount; mti++) {
            MiscTweak mt = MiscTweak.allTweaks.get(mti);
            JCheckBox mtCB = tweakCheckBoxes.get(mti);
            mtCB.setSelected((mtsSelected & mt.getValue()) != 0);
        }

        this.enableOrDisableSubControls();
    }

    private Settings createSettingsFromState(CustomNamesSet customNames) {
        Settings settings = new Settings();
        settings.setRomName(this.romHandler.getROMName());

        settings.setLimitPokemon(limitPokemonCheckBox.isSelected() && limitPokemonCheckBox.isVisible());
        settings.setCurrentRestrictions(currentRestrictions);
        settings.setBanIrregularAltFormes(noIrregularAltFormesCheckBox.isSelected() && noIrregularAltFormesCheckBox.isVisible());
        settings.setRaceMode(raceModeCheckBox.isSelected());
        settings.setExportLevelCaps(genExportLevelCapsCheckBox.isSelected());
        if (genIntroPanel.isVisible()) {
            int introOrd = getSelectedOptionValue(genIntroModComboBox);
            if (introOrd >= 0 && introOrd < Settings.IntroPokemonMod.values().length) {
                settings.setIntroPokemonMod(Settings.IntroPokemonMod.values()[introOrd]);
            }
            settings.setCustomIntroPokemon(Math.max(0, genIntroCustomComboBox.getSelectedIndex()));
        } else {
            settings.setIntroPokemonMod(Settings.IntroPokemonMod.UNCHANGED);
            settings.setCustomIntroPokemon(0);
        }

        settings.setChangeImpossibleEvolutions(peChangeImpossibleEvosCheckBox.isSelected() && peChangeImpossibleEvosCheckBox.isVisible());
        settings.setUpdateMoves(mdUpdateMovesCheckBox.isSelected() && mdUpdateMovesCheckBox.isVisible());
        settings.setUpdateMovesToGeneration(mdUpdateComboBox.getSelectedIndex() + (romHandler.generationOfPokemon()+1));
        settings.setRandomizeTrainerNames(tpRandomizeTrainerNamesCheckBox.isSelected());
        settings.setRandomizeTrainerClassNames(tpRandomizeTrainerClassNamesCheckBox.isSelected());

        settings.setBaseStatisticsMod(pbsUnchangedRadioButton.isSelected(), pbsShuffleRadioButton.isSelected(),
                pbsRandomRadioButton.isSelected());
        settings.setBaseStatsFollowEvolutions(pbsFollowEvolutionsCheckBox.isSelected());
        settings.setUpdateBaseStats(pbsUpdateBaseStatsCheckBox.isSelected() && pbsUpdateBaseStatsCheckBox.isVisible());
        settings.setUpdateBaseStatsToGeneration(pbsUpdateComboBox.getSelectedIndex() + (Math.max(6,romHandler.generationOfPokemon()+1)));
        settings.setStandardizeEXPCurves(pbsStandardizeEXPCurvesCheckBox.isSelected());
        settings.setExpCurveMod(pbsLegendariesSlowRadioButton.isSelected(), pbsStrongLegendariesSlowRadioButton.isSelected(),
                pbsAllMediumFastRadioButton.isSelected());
        ExpCurve[] expCurves = getEXPCurvesForGeneration(romHandler.generationOfPokemon());
        settings.setSelectedEXPCurve(expCurves[pbsEXPCurveComboBox.getSelectedIndex()]);
        settings.setBaseStatsFollowMegaEvolutions(pbsFollowMegaEvosCheckBox.isSelected() && pbsFollowMegaEvosCheckBox.isVisible());
        settings.setAssignEvoStatsRandomly(pbsAssignEvoStatsRandomlyCheckBox.isSelected() && pbsAssignEvoStatsRandomlyCheckBox.isVisible());

        settings.setAbilitiesMod(paUnchangedRadioButton.isSelected(), paRandomRadioButton.isSelected());
        settings.setAllowWonderGuard(paAllowWonderGuardCheckBox.isSelected());
        settings.setAbilitiesFollowEvolutions(paFollowEvolutionsCheckBox.isSelected());
        settings.setBanTrappingAbilities(paTrappingAbilitiesCheckBox.isSelected());
        settings.setBanNegativeAbilities(paNegativeAbilitiesCheckBox.isSelected());
        settings.setBanBadAbilities(paBadAbilitiesCheckBox.isSelected());
        settings.setAbilitiesFollowMegaEvolutions(paFollowMegaEvosCheckBox.isSelected());
        settings.setWeighDuplicateAbilitiesTogether(paWeighDuplicatesTogetherCheckBox.isSelected());
        settings.setEnsureTwoAbilities(paEnsureTwoAbilitiesCheckbox.isSelected());

        settings.setTypesMod(ptUnchangedRadioButton.isSelected(), ptRandomFollowEvolutionsRadioButton.isSelected(),
                ptRandomCompletelyRadioButton.isSelected());
        settings.setTypesFollowMegaEvolutions(ptFollowMegaEvosCheckBox.isSelected() && ptFollowMegaEvosCheckBox.isVisible());
        settings.setBlockBrokenMovesetMoves(pmsNoGameBreakingMovesCheckBox.isSelected());
        settings.setDualTypeOnly(ptIsDualTypeCheckBox.isSelected());

        settings.setMakeEvolutionsEasier(peMakeEvolutionsEasierCheckBox.isSelected());
        settings.setRemoveTimeBasedEvolutions(peRemoveTimeBasedEvolutionsCheckBox.isSelected());

        Settings.StartersMod selectedStarterMod = Settings.StartersMod.UNCHANGED;
        if (spCustomRadioButton.isSelected()) {
            selectedStarterMod = Settings.StartersMod.CUSTOM;
        } else if (spRandomCompletelyRadioButton.isSelected()) {
            selectedStarterMod = Settings.StartersMod.COMPLETELY_RANDOM;
        } else if (spRandomTwoEvosRadioButton.isSelected()) {
            selectedStarterMod = Settings.StartersMod.RANDOM_WITH_TWO_EVOLUTIONS;
        } else if (spSameTypeBaseRadioButton.isSelected()) {
            selectedStarterMod = Settings.StartersMod.RANDOM_SAME_TYPE_BASE;
        } else if (spTriangleRadioButton.isSelected()) {
            selectedStarterMod = Settings.StartersMod.RANDOM_TRIANGLE;
        } else if (spNoEvoRadioButton.isSelected()) {
            selectedStarterMod = Settings.StartersMod.RANDOM_NO_EVOLUTIONS;
        }
        settings.setStartersMod(selectedStarterMod);
        settings.setStarterSameTypeOrdinal(getSelectedOptionValue(spSameTypeComboBox));
        int[] sfType = new int[3];
        int[] sfGen = new int[3];
        int[] sfEvo = new int[3];
        for (int i = 0; i < 3; i++) {
            sfType[i] = getSelectedOptionValue(spFilterTypeCombos[i]);
            sfGen[i] = getSelectedOptionValue(spFilterGenCombos[i]);
            sfEvo[i] = getSelectedOptionValue(spFilterEvoCombos[i]);
        }
        settings.setStarterFilterType(sfType);
        settings.setStarterFilterGen(sfGen);
        settings.setStarterFilterEvo(sfEvo);
        settings.setRandomizeStartersHeldItems(spRandomizeStarterHeldItemsCheckBox.isSelected() && spRandomizeStarterHeldItemsCheckBox.isVisible());
        settings.setBanBadRandomStarterHeldItems(spBanBadItemsCheckBox.isSelected() && spBanBadItemsCheckBox.isVisible());
        settings.setAllowStarterAltFormes(spAllowAltFormesCheckBox.isSelected() && spAllowAltFormesCheckBox.isVisible());

        int[] customStarters = new int[] { spComboBox1.getSelectedIndex() + 1,
                spComboBox2.getSelectedIndex() + 1, spComboBox3.getSelectedIndex() + 1 };
        settings.setCustomStarters(customStarters);

        settings.setEvolutionsMod(peUnchangedRadioButton.isSelected(), peRandomRadioButton.isSelected(), peRandomEveryLevelRadioButton.isSelected());
        settings.setEvosSimilarStrength(peSimilarStrengthCheckBox.isSelected());
        settings.setEvosSameTyping(peSameTypingCheckBox.isSelected());
        settings.setEvosMaxThreeStages(peLimitEvolutionsToThreeCheckBox.isSelected());
        settings.setEvosForceChange(peForceChangeCheckBox.isSelected());
        settings.setEvosAllowAltFormes(peAllowAltFormesCheckBox.isSelected() && peAllowAltFormesCheckBox.isVisible());

        settings.setRandomizeMoveAccuracies(mdRandomizeMoveAccuracyCheckBox.isSelected());
        settings.setRandomizeMoveCategory(mdRandomizeMoveCategoryCheckBox.isSelected());
        settings.setRandomizeMovePowers(mdRandomizeMovePowerCheckBox.isSelected());
        settings.setRandomizeMovePPs(mdRandomizeMovePPCheckBox.isSelected());
        settings.setRandomizeMoveTypes(mdRandomizeMoveTypesCheckBox.isSelected());

        settings.setMovesetsMod(pmsUnchangedRadioButton.isSelected(), pmsRandomPreferringSameTypeRadioButton.isSelected(),
                pmsRandomCompletelyRadioButton.isSelected(), pmsMetronomeOnlyModeRadioButton.isSelected());
        settings.setStartWithGuaranteedMoves(pmsGuaranteedLevel1MovesCheckBox.isSelected() && pmsGuaranteedLevel1MovesCheckBox.isVisible());
        settings.setGuaranteedMoveCount(pmsGuaranteedLevel1MovesSlider.getValue());
        settings.setReorderDamagingMoves(pmsReorderDamagingMovesCheckBox.isSelected());

        settings.setMovesetsForceGoodDamaging(pmsForceGoodDamagingCheckBox.isSelected());
        settings.setMovesetsGoodDamagingPercent(pmsForceGoodDamagingSlider.getValue());
        settings.setBlockBrokenMovesetMoves(pmsNoGameBreakingMovesCheckBox.isSelected());
        settings.setEvolutionMovesForAll(pmsEvolutionMovesCheckBox.isVisible() &&
                pmsEvolutionMovesCheckBox.isSelected());
        settings.setEarlyGameMoveSafety(pmsEarlyGameMoveSafetyCheckBox.isSelected()
                && pmsEarlyGameMoveSafetyCheckBox.isEnabled());

        settings.setTrainersMod(isTrainerSetting(TRAINER_UNCHANGED), isTrainerSetting(TRAINER_RANDOM),
                isTrainerSetting(TRAINER_RANDOM_EVEN), isTrainerSetting(TRAINER_RANDOM_EVEN_MAIN),
                isTrainerSetting(TRAINER_TYPE_THEMED), isTrainerSetting(TRAINER_TYPE_THEMED_ELITE4_GYMS));
        settings.setTrainersUsePokemonOfSimilarStrength(tpSimilarStrengthCheckBox.isSelected());
        settings.setRivalCarriesStarterThroughout(tpRivalCarriesStarterCheckBox.isSelected());
        settings.setTrainersMatchTypingDistribution(tpWeightTypesCheckBox.isSelected());
        settings.setTrainersBlockLegendaries(tpDontUseLegendariesCheckBox.isSelected());
        settings.setTrainersBlockEarlyWonderGuard(tpNoEarlyWonderGuardCheckBox.isSelected());
        settings.setTrainersForceFullyEvolved(tpForceFullyEvolvedAtCheckBox.isSelected());
        settings.setTrainersForceFullyEvolvedLevel(tpForceFullyEvolvedAtSlider.getValue());
        settings.setTrainersLevelModified(tpPercentageLevelModifierCheckBox.isSelected());
        settings.setTrainersLevelModifier(tpPercentageLevelModifierSlider.getValue());
        settings.setEliteFourUniquePokemonNumber(tpEliteFourUniquePokemonCheckBox.isVisible() && tpEliteFourUniquePokemonCheckBox.isSelected() ? (int)tpEliteFourUniquePokemonSpinner.getValue() : 0);
        settings.setAllowTrainerAlternateFormes(tpAllowAlternateFormesCheckBox.isSelected() && tpAllowAlternateFormesCheckBox.isVisible());
        settings.setSwapTrainerMegaEvos(tpSwapMegaEvosCheckBox.isSelected() && tpSwapMegaEvosCheckBox.isVisible());
        settings.setDoubleBattleMode(tpDoubleBattleModeCheckBox.isVisible() && tpDoubleBattleModeCheckBox.isSelected());
        settings.setAdditionalBossTrainerPokemon(tpBossTrainersCheckBox.isVisible() && tpBossTrainersCheckBox.isSelected() ? (int)tpBossTrainersSpinner.getValue() : 0);
        settings.setAdditionalImportantTrainerPokemon(tpImportantTrainersCheckBox.isVisible() && tpImportantTrainersCheckBox.isSelected() ? (int)tpImportantTrainersSpinner.getValue() : 0);
        settings.setAdditionalRegularTrainerPokemon(tpRegularTrainersCheckBox.isVisible() && tpRegularTrainersCheckBox.isSelected() ? (int)tpRegularTrainersSpinner.getValue() : 0);
        settings.setShinyChance(tpRandomShinyTrainerPokemonCheckBox.isVisible() && tpRandomShinyTrainerPokemonCheckBox.isSelected());
        settings.setBetterTrainerMovesets(tpBetterMovesetsCheckBox.isVisible() && tpBetterMovesetsCheckBox.isSelected());
        settings.setRandomizeHeldItemsForBossTrainerPokemon(tpBossTrainersItemsCheckBox.isVisible() && tpBossTrainersItemsCheckBox.isSelected());
        settings.setRandomizeHeldItemsForImportantTrainerPokemon(tpImportantTrainersItemsCheckBox.isVisible() && tpImportantTrainersItemsCheckBox.isSelected());
        settings.setRandomizeHeldItemsForRegularTrainerPokemon(tpRegularTrainersItemsCheckBox.isVisible() && tpRegularTrainersItemsCheckBox.isSelected());
        settings.setConsumableItemsOnlyForTrainers(tpConsumableItemsOnlyCheckBox.isVisible() && tpConsumableItemsOnlyCheckBox.isSelected());
        settings.setSensibleItemsOnlyForTrainers(tpSensibleItemsCheckBox.isVisible() && tpSensibleItemsCheckBox.isSelected());
        settings.setHighestLevelGetsItemsForTrainers(tpHighestLevelGetsItemCheckBox.isVisible() && tpHighestLevelGetsItemCheckBox.isSelected());
        settings.setTrainersKeepLegendariesSeparate(tpKeepLegendariesSeparateCheckBox.isSelected()
                && tpKeepLegendariesSeparateCheckBox.isEnabled());
        int trStageOrd = getSelectedOptionValue(tpEvoStageComboBox);
        if (trStageOrd >= 0 && trStageOrd < Settings.TrainerEvolutionStageMod.values().length) {
            settings.setTrainerEvolutionStageMod(Settings.TrainerEvolutionStageMod.values()[trStageOrd]);
        }

        settings.setTotemPokemonMod(totpUnchangedRadioButton.isSelected(), totpRandomRadioButton.isSelected(), totpRandomSimilarStrengthRadioButton.isSelected());
        settings.setAllyPokemonMod(totpAllyUnchangedRadioButton.isSelected(), totpAllyRandomRadioButton.isSelected(), totpAllyRandomSimilarStrengthRadioButton.isSelected());
        settings.setAuraMod(totpAuraUnchangedRadioButton.isSelected(), totpAuraRandomRadioButton.isSelected(), totpAuraRandomSameStrengthRadioButton.isSelected());
        settings.setRandomizeTotemHeldItems(totpRandomizeHeldItemsCheckBox.isSelected());
        settings.setAllowTotemAltFormes(totpAllowAltFormesCheckBox.isSelected());
        settings.setTotemLevelsModified(totpPercentageLevelModifierCheckBox.isSelected());
        settings.setTotemLevelModifier(totpPercentageLevelModifierSlider.getValue());
        settings.setTotemsKeepLegendariesSeparate(totpKeepLegendariesSeparateCheckBox.isVisible()
                && totpKeepLegendariesSeparateCheckBox.isEnabled()
                && totpKeepLegendariesSeparateCheckBox.isSelected());
        int totStageOrd = getSelectedOptionValue(totpEvoStageComboBox);
        if (totpPanel.isVisible() && totStageOrd >= 0 && totStageOrd < Settings.TrainerEvolutionStageMod.values().length) {
            settings.setTotemEvolutionStageMod(Settings.TrainerEvolutionStageMod.values()[totStageOrd]);
        }

        settings.setWildPokemonMod(wpUnchangedRadioButton.isSelected(), wpRandomRadioButton.isSelected(), wpArea1To1RadioButton.isSelected(),
                wpGlobal1To1RadioButton.isSelected());
        settings.setWildPokemonRestrictionMod(wpARNoneRadioButton.isSelected(), wpARSimilarStrengthRadioButton.isSelected(),
                wpARCatchEmAllModeRadioButton.isSelected(), wpARTypeThemeAreasRadioButton.isSelected());
        settings.setUseTimeBasedEncounters(wpUseTimeBasedEncountersCheckBox.isSelected());
        settings.setUseMinimumCatchRate(wpSetMinimumCatchRateCheckBox.isSelected());
        settings.setMinimumCatchRateLevel(wpSetMinimumCatchRateSlider.getValue());
        settings.setBlockWildLegendaries(wpDontUseLegendariesCheckBox.isSelected());
        settings.setRandomizeWildPokemonHeldItems(wpRandomizeHeldItemsCheckBox.isSelected() && wpRandomizeHeldItemsCheckBox.isVisible());
        settings.setBanBadRandomWildPokemonHeldItems(wpBanBadItemsCheckBox.isSelected() && wpBanBadItemsCheckBox.isVisible());
        settings.setBalanceShakingGrass(wpBalanceShakingGrassPokemonCheckBox.isSelected() && wpBalanceShakingGrassPokemonCheckBox.isVisible());
        settings.setWildLevelsModified(wpPercentageLevelModifierCheckBox.isSelected());
        settings.setWildLevelModifier(wpPercentageLevelModifierSlider.getValue());
        settings.setAllowWildAltFormes(wpAllowAltFormesCheckBox.isSelected() && wpAllowAltFormesCheckBox.isVisible());
        settings.setWildKeepLegendariesSeparate(wpKeepLegendariesSeparateCheckBox.isSelected()
                && wpKeepLegendariesSeparateCheckBox.isEnabled());
        int wildStageOrd = getSelectedOptionValue(wpEvoStageComboBox);
        if (wildStageOrd >= 0 && wildStageOrd < Settings.WildEvolutionStageMod.values().length) {
            settings.setWildEvolutionStageMod(Settings.WildEvolutionStageMod.values()[wildStageOrd]);
        }

        settings.setStaticPokemonMod(stpUnchangedRadioButton.isSelected(), stpSwapLegendariesSwapStandardsRadioButton.isSelected(),
                stpRandomCompletelyRadioButton.isSelected(), stpRandomSimilarStrengthRadioButton.isSelected());
        settings.setLimitMainGameLegendaries(stpLimitMainGameLegendariesCheckBox.isSelected() && stpLimitMainGameLegendariesCheckBox.isVisible());
        settings.setLimit600(stpRandomize600BSTCheckBox.isSelected());
        settings.setAllowStaticAltFormes(stpAllowAltFormesCheckBox.isSelected() && stpAllowAltFormesCheckBox.isVisible());
        settings.setSwapStaticMegaEvos(stpSwapMegaEvosCheckBox.isSelected() && stpSwapMegaEvosCheckBox.isVisible());
        settings.setStaticLevelModified(stpPercentageLevelModifierCheckBox.isSelected());
        settings.setStaticLevelModifier(stpPercentageLevelModifierSlider.getValue());
        settings.setCorrectStaticMusic(stpFixMusicCheckBox.isSelected() && stpFixMusicCheckBox.isVisible());

        settings.setTmsMod(tmUnchangedRadioButton.isSelected(), tmRandomRadioButton.isSelected());

        settings.setTmsHmsCompatibilityMod(thcUnchangedRadioButton.isSelected(), thcRandomPreferSameTypeRadioButton.isSelected(),
                thcRandomCompletelyRadioButton.isSelected(), thcFullCompatibilityRadioButton.isSelected());
        settings.setTmLevelUpMoveSanity(tmLevelupMoveSanityCheckBox.isSelected());
        settings.setKeepFieldMoveTMs(tmKeepFieldMoveTMsCheckBox.isSelected());
        settings.setFullHMCompat(tmFullHMCompatibilityCheckBox.isSelected() && tmFullHMCompatibilityCheckBox.isVisible());
        settings.setTmsForceGoodDamaging(tmForceGoodDamagingCheckBox.isSelected());
        settings.setTmsGoodDamagingPercent(tmForceGoodDamagingSlider.getValue());
        settings.setBlockBrokenTMMoves(tmNoGameBreakingMovesCheckBox.isSelected());
        settings.setTmsFollowEvolutions(tmFollowEvolutionsCheckBox.isSelected());

        settings.setMoveTutorMovesMod(mtUnchangedRadioButton.isSelected(), mtRandomRadioButton.isSelected());
        settings.setMoveTutorsCompatibilityMod(mtcUnchangedRadioButton.isSelected(), mtcRandomPreferSameTypeRadioButton.isSelected(),
                mtcRandomCompletelyRadioButton.isSelected(), mtcFullCompatibilityRadioButton.isSelected());
        settings.setTutorLevelUpMoveSanity(mtLevelupMoveSanityCheckBox.isSelected());
        settings.setKeepFieldMoveTutors(mtKeepFieldMoveTutorsCheckBox.isSelected());
        settings.setTutorsForceGoodDamaging(mtForceGoodDamagingCheckBox.isSelected());
        settings.setTutorsGoodDamagingPercent(mtForceGoodDamagingSlider.getValue());
        settings.setBlockBrokenTutorMoves(mtNoGameBreakingMovesCheckBox.isSelected());
        settings.setTutorFollowEvolutions(mtFollowEvolutionsCheckBox.isSelected());

        settings.setInGameTradesMod(igtUnchangedRadioButton.isSelected(), igtRandomizeGivenPokemonOnlyRadioButton.isSelected(), igtRandomizeBothRequestedGivenRadioButton.isSelected());
        settings.setRandomizeInGameTradesItems(igtRandomizeItemsCheckBox.isSelected());
        settings.setRandomizeInGameTradesIVs(igtRandomizeIVsCheckBox.isSelected());
        settings.setRandomizeInGameTradesNicknames(igtRandomizeNicknamesCheckBox.isSelected());
        settings.setRandomizeInGameTradesOTs(igtRandomizeOTsCheckBox.isSelected());

        settings.setFieldItemsMod(fiUnchangedRadioButton.isSelected(), fiShuffleRadioButton.isSelected(), fiRandomRadioButton.isSelected(), fiRandomEvenDistributionRadioButton.isSelected());
        settings.setBanBadRandomFieldItems(fiBanBadItemsCheckBox.isSelected());

        settings.setShopItemsMod(shUnchangedRadioButton.isSelected(), shShuffleRadioButton.isSelected(), shRandomRadioButton.isSelected());
        settings.setBanBadRandomShopItems(shBanBadItemsCheckBox.isSelected());
        settings.setBanRegularShopItems(shBanRegularShopItemsCheckBox.isSelected());
        settings.setBanOPShopItems(shBanOverpoweredShopItemsCheckBox.isSelected());
        settings.setBalanceShopPrices(shBalanceShopItemPricesCheckBox.isSelected());
        settings.setGuaranteeEvolutionItems(shGuaranteeEvolutionItemsCheckBox.isSelected());
        settings.setGuaranteeXItems(shGuaranteeXItemsCheckBox.isSelected());
        settings.setGuaranteeTMItems(shGuaranteeTMItemsCheckBox.isSelected());

        settings.setPickupItemsMod(puUnchangedRadioButton.isSelected(), puRandomRadioButton.isSelected());
        settings.setBanBadRandomPickupItems(puBanBadItemsCheckBox.isSelected());

        int currentMiscTweaks = 0;
        int mtCount = MiscTweak.allTweaks.size();

        for (int mti = 0; mti < mtCount; mti++) {
            MiscTweak mt = MiscTweak.allTweaks.get(mti);
            JCheckBox mtCB = tweakCheckBoxes.get(mti);
            if (mtCB.isSelected()) {
                currentMiscTweaks |= mt.getValue();
            }
        }

        settings.setCurrentMiscTweaks(currentMiscTweaks);

        settings.setCustomNames(customNames);

        return settings;
    }

    private Settings getCurrentSettings() throws IOException {
        return createSettingsFromState(FileFunctions.getCustomNames());
    }

    private void attemptToLogException(Exception ex, String baseMessageKey, String noLogMessageKey,
                                       String settingsString, String seedString) {
        attemptToLogException(ex, baseMessageKey, noLogMessageKey, false, settingsString, seedString);
    }

    private void attemptToLogException(Exception ex, String baseMessageKey, String noLogMessageKey, boolean showMessage,
                                       String settingsString, String seedString) {

        // Make sure the operation dialog doesn't show up over the error
        // dialog
        SwingUtilities.invokeLater(() -> NewRandomizerGUI.this.opDialog.setVisible(false));

        Date now = new Date();
        SimpleDateFormat ft = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss");
        try {
            String errlog = "error_" + ft.format(now) + ".txt";
            PrintStream ps = new PrintStream(new FileOutputStream(errlog));
            ps.println("Randomizer Version: UPR ZX-GAS1312 v" + Version.VERSION_STRING);
            if (seedString != null) {
                ps.println("Seed: " + seedString);
            }
            if (settingsString != null) {
                ps.println("Settings String: " + Version.VERSION + settingsString);
            }
            ps.println("Java Version: " + System.getProperty("java.version") + ", " + System.getProperty("java.vm.name"));
            PrintStream e1 = System.err;
            System.setErr(ps);
            if (this.romHandler != null) {
                try {
                    ps.println("ROM: " + romHandler.getROMName());
                    ps.println("Code: " + romHandler.getROMCode());
                    ps.println("Reported Support Level: " + romHandler.getSupportLevel());
                    ps.println();
                } catch (Exception ex2) {
                    // Do nothing, just don't fail
                }
            }
            ex.printStackTrace();
            ps.println();
            ps.println("--ROM Diagnostics--");
            if (!romHandler.isRomValid()) {
                ps.println(bundle.getString("Log.InvalidRomLoaded"));
            }
            romHandler.printRomDiagnostics(ps);
            System.setErr(e1);
            ps.close();
            if (showMessage) {
                JOptionPane.showMessageDialog(mainPanel,
                        String.format(bundle.getString(baseMessageKey), ex.getMessage(), errlog));
            } else {
                JOptionPane.showMessageDialog(mainPanel, String.format(bundle.getString(baseMessageKey), errlog));
            }
        } catch (Exception logex) {
            if (showMessage) {
                JOptionPane.showMessageDialog(mainPanel, String.format(bundle.getString(noLogMessageKey), ex.getMessage()));
            } else {
                JOptionPane.showMessageDialog(mainPanel, bundle.getString(noLogMessageKey));
            }
        }
    }

    public String getValidRequiredROMName(String config, CustomNamesSet customNames)
            throws UnsupportedEncodingException, InvalidSupplementFilesException {
        try {
            Utils.validatePresetSupplementFiles(config, customNames);
        } catch (InvalidSupplementFilesException e) {
            switch (e.getType()) {
                case CUSTOM_NAMES:
                    JOptionPane.showMessageDialog(null, bundle.getString("GUI.presetDifferentCustomNames"));
                    break;
                default:
                    throw e;
            }
        }
        byte[] data = Base64.getDecoder().decode(config);

        int nameLength = data[Settings.LENGTH_OF_SETTINGS_DATA] & 0xFF;
        if (data.length != Settings.LENGTH_OF_SETTINGS_DATA + 9 + nameLength) {
            return null; // not valid length
        }
        return new String(data, Settings.LENGTH_OF_SETTINGS_DATA + 1, nameLength, "US-ASCII");
    }

    private void initialState() {

        romNameLabel.setText(bundle.getString("GUI.noRomLoaded"));
        romCodeLabel.setText("");
        romSupportLabel.setText("");

        gameMascotLabel.setIcon(emptyIcon);

        limitPokemonCheckBox.setVisible(true);
        limitPokemonCheckBox.setEnabled(false);
        limitPokemonCheckBox.setSelected(false);
        limitPokemonButton.setVisible(true);
        limitPokemonButton.setEnabled(false);
        noIrregularAltFormesCheckBox.setVisible(true);
        noIrregularAltFormesCheckBox.setEnabled(false);
        noIrregularAltFormesCheckBox.setSelected(false);
        raceModeCheckBox.setVisible(true);
        raceModeCheckBox.setEnabled(false);
        raceModeCheckBox.setSelected(false);
        genExportLevelCapsCheckBox.setVisible(true);
        genExportLevelCapsCheckBox.setEnabled(false);
        genExportLevelCapsCheckBox.setSelected(false);
        genPresetComboBox.setEnabled(false);
        if (genPresetComboBox.getItemCount() > 0) {
            genPresetComboBox.setSelectedIndex(0);
        }
        genPresetApplyButton.setEnabled(false);
        genIntroPanel.setVisible(true);
        genIntroModComboBox.setEnabled(false);
        if (genIntroModComboBox.getItemCount() > 0) {
            genIntroModComboBox.setSelectedIndex(0);
        }
        genIntroCustomComboBox.setEnabled(false);
        genIntroCustomComboBox.setModel(new DefaultComboBoxModel<>(new String[] { "--" }));
        genIntroCustomComboBox.setSelectedIndex(0);
        genLangLabel.setVisible(true);
        genLangComboBox.setVisible(true);
        genLangComboBox.setEnabled(true);
        if (genLangComboBox.getItemCount() >= 2) {
            boolean prev = isSwitchingLanguage;
            isSwitchingLanguage = true;
            try {
                genLangComboBox.setSelectedIndex("en".equalsIgnoreCase(configuredLanguage) ? 1 : 0);
            } finally {
                isSwitchingLanguage = prev;
            }
        }

        currentRestrictions = null;

        openROMButton.setVisible(true);
        openROMButton.setEnabled(true);
        openROMButton.setSelected(false);
        randomizeSaveButton.setVisible(true);
        randomizeSaveButton.setEnabled(true);
        randomizeSaveButton.setSelected(false);
        premadeSeedButton.setVisible(true);
        premadeSeedButton.setEnabled(true);
        premadeSeedButton.setSelected(false);
        settingsButton.setVisible(true);
        settingsButton.setEnabled(true);
        settingsButton.setSelected(false);

        loadSettingsButton.setVisible(true);
        loadSettingsButton.setEnabled(false);
        loadSettingsButton.setSelected(false);
        saveSettingsButton.setVisible(true);
        saveSettingsButton.setEnabled(false);
        saveSettingsButton.setSelected(false);
        pbsUnchangedRadioButton.setVisible(true);
        pbsUnchangedRadioButton.setEnabled(false);
        pbsUnchangedRadioButton.setSelected(false);
        pbsShuffleRadioButton.setVisible(true);
        pbsShuffleRadioButton.setEnabled(false);
        pbsShuffleRadioButton.setSelected(false);
        pbsRandomRadioButton.setVisible(true);
        pbsRandomRadioButton.setEnabled(false);
        pbsRandomRadioButton.setSelected(false);
        pbsLegendariesSlowRadioButton.setVisible(true);
        pbsLegendariesSlowRadioButton.setEnabled(false);
        pbsLegendariesSlowRadioButton.setSelected(false);
        pbsStrongLegendariesSlowRadioButton.setVisible(true);
        pbsStrongLegendariesSlowRadioButton.setEnabled(false);
        pbsStrongLegendariesSlowRadioButton.setSelected(false);
        pbsAllMediumFastRadioButton.setVisible(true);
        pbsAllMediumFastRadioButton.setEnabled(false);
        pbsAllMediumFastRadioButton.setSelected(false);
        pbsStandardizeEXPCurvesCheckBox.setVisible(true);
        pbsStandardizeEXPCurvesCheckBox.setEnabled(false);
        pbsStandardizeEXPCurvesCheckBox.setSelected(false);
        pbsEXPCurveComboBox.setVisible(true);
        pbsEXPCurveComboBox.setEnabled(false);
        pbsEXPCurveComboBox.setSelectedIndex(0);
        pbsEXPCurveComboBox.setModel(new DefaultComboBoxModel<>(new String[] { "Medium Fast" }));
        pbsFollowEvolutionsCheckBox.setVisible(true);
        pbsFollowEvolutionsCheckBox.setEnabled(false);
        pbsFollowEvolutionsCheckBox.setSelected(false);
        pbsUpdateBaseStatsCheckBox.setVisible(true);
        pbsUpdateBaseStatsCheckBox.setEnabled(false);
        pbsUpdateBaseStatsCheckBox.setSelected(false);
        pbsFollowMegaEvosCheckBox.setVisible(true);
        pbsFollowMegaEvosCheckBox.setEnabled(false);
        pbsFollowMegaEvosCheckBox.setSelected(false);
        pbsUpdateComboBox.setVisible(true);
        pbsUpdateComboBox.setEnabled(false);
        pbsUpdateComboBox.setSelectedIndex(0);
        pbsUpdateComboBox.setModel(new DefaultComboBoxModel<>(new String[] { "--" }));
        pbsAssignEvoStatsRandomlyCheckBox.setVisible(true);
        pbsAssignEvoStatsRandomlyCheckBox.setEnabled(false);
        pbsAssignEvoStatsRandomlyCheckBox.setSelected(false);
        ptUnchangedRadioButton.setVisible(true);
        ptUnchangedRadioButton.setEnabled(false);
        ptUnchangedRadioButton.setSelected(false);
        ptRandomFollowEvolutionsRadioButton.setVisible(true);
        ptRandomFollowEvolutionsRadioButton.setEnabled(false);
        ptRandomFollowEvolutionsRadioButton.setSelected(false);
        ptRandomCompletelyRadioButton.setVisible(true);
        ptRandomCompletelyRadioButton.setEnabled(false);
        ptRandomCompletelyRadioButton.setSelected(false);
        ptFollowMegaEvosCheckBox.setVisible(true);
        ptFollowMegaEvosCheckBox.setEnabled(false);
        ptFollowMegaEvosCheckBox.setSelected(false);
        ptIsDualTypeCheckBox.setVisible(true);
        ptIsDualTypeCheckBox.setEnabled(false);
        ptIsDualTypeCheckBox.setSelected(false);
        pokemonAbilitiesPanel.setVisible(true);
        paUnchangedRadioButton.setVisible(true);
        paUnchangedRadioButton.setEnabled(false);
        paUnchangedRadioButton.setSelected(false);
        paRandomRadioButton.setVisible(true);
        paRandomRadioButton.setEnabled(false);
        paRandomRadioButton.setSelected(false);
        paAllowWonderGuardCheckBox.setVisible(true);
        paAllowWonderGuardCheckBox.setEnabled(false);
        paAllowWonderGuardCheckBox.setSelected(false);
        paFollowEvolutionsCheckBox.setVisible(true);
        paFollowEvolutionsCheckBox.setEnabled(false);
        paFollowEvolutionsCheckBox.setSelected(false);
        paTrappingAbilitiesCheckBox.setVisible(true);
        paTrappingAbilitiesCheckBox.setEnabled(false);
        paTrappingAbilitiesCheckBox.setSelected(false);
        paNegativeAbilitiesCheckBox.setVisible(true);
        paNegativeAbilitiesCheckBox.setEnabled(false);
        paNegativeAbilitiesCheckBox.setSelected(false);
        paBadAbilitiesCheckBox.setVisible(true);
        paBadAbilitiesCheckBox.setEnabled(false);
        paBadAbilitiesCheckBox.setSelected(false);
        paFollowMegaEvosCheckBox.setVisible(true);
        paFollowMegaEvosCheckBox.setEnabled(false);
        paFollowMegaEvosCheckBox.setSelected(false);
        paWeighDuplicatesTogetherCheckBox.setVisible(true);
        paWeighDuplicatesTogetherCheckBox.setEnabled(false);
        paWeighDuplicatesTogetherCheckBox.setSelected(false);
        paEnsureTwoAbilitiesCheckbox.setVisible(true);
        paEnsureTwoAbilitiesCheckbox.setEnabled(false);
        paEnsureTwoAbilitiesCheckbox.setSelected(false);
        peUnchangedRadioButton.setVisible(true);
        peUnchangedRadioButton.setEnabled(false);
        peUnchangedRadioButton.setSelected(false);
        peRandomRadioButton.setVisible(true);
        peRandomRadioButton.setEnabled(false);
        peRandomRadioButton.setSelected(false);
        peRandomEveryLevelRadioButton.setVisible(true);
        peRandomEveryLevelRadioButton.setEnabled(false);
        peRandomEveryLevelRadioButton.setSelected(false);
        peSimilarStrengthCheckBox.setVisible(true);
        peSimilarStrengthCheckBox.setEnabled(false);
        peSimilarStrengthCheckBox.setSelected(false);
        peSameTypingCheckBox.setVisible(true);
        peSameTypingCheckBox.setEnabled(false);
        peSameTypingCheckBox.setSelected(false);
        peLimitEvolutionsToThreeCheckBox.setVisible(true);
        peLimitEvolutionsToThreeCheckBox.setEnabled(false);
        peLimitEvolutionsToThreeCheckBox.setSelected(false);
        peForceChangeCheckBox.setVisible(true);
        peForceChangeCheckBox.setEnabled(false);
        peForceChangeCheckBox.setSelected(false);
        peChangeImpossibleEvosCheckBox.setVisible(true);
        peChangeImpossibleEvosCheckBox.setEnabled(false);
        peChangeImpossibleEvosCheckBox.setSelected(false);
        peMakeEvolutionsEasierCheckBox.setVisible(true);
        peMakeEvolutionsEasierCheckBox.setEnabled(false);
        peMakeEvolutionsEasierCheckBox.setSelected(false);
        peRemoveTimeBasedEvolutionsCheckBox.setVisible(true);
        peRemoveTimeBasedEvolutionsCheckBox.setEnabled(false);
        peRemoveTimeBasedEvolutionsCheckBox.setSelected(false);
        peAllowAltFormesCheckBox.setVisible(true);
        peAllowAltFormesCheckBox.setEnabled(false);
        peAllowAltFormesCheckBox.setSelected(false);
        spUnchangedRadioButton.setVisible(true);
        spUnchangedRadioButton.setEnabled(false);
        spUnchangedRadioButton.setSelected(false);
        spCustomRadioButton.setVisible(true);
        spCustomRadioButton.setEnabled(false);
        spCustomRadioButton.setSelected(false);
        spRandomCompletelyRadioButton.setVisible(true);
        spRandomCompletelyRadioButton.setEnabled(false);
        spRandomCompletelyRadioButton.setSelected(false);
        spRandomTwoEvosRadioButton.setVisible(true);
        spRandomTwoEvosRadioButton.setEnabled(false);
        spRandomTwoEvosRadioButton.setSelected(false);
        spSameTypeBaseRadioButton.setVisible(true);
        spSameTypeBaseRadioButton.setEnabled(false);
        spSameTypeBaseRadioButton.setSelected(false);
        spSameTypeComboBox.setVisible(true);
        spSameTypeComboBox.setEnabled(false);
        spSameTypeComboBox.setModel(new DefaultComboBoxModel<>(new ComboOption[] { new ComboOption(0, bundle.getString("GUI.spSameType.random")) }));
        spSameTypeComboBox.setSelectedIndex(0);
        spCustomSetAllRandomButton.setVisible(true);
        spCustomSetAllRandomButton.setEnabled(false);
        spTriangleRadioButton.setVisible(true);
        spTriangleRadioButton.setEnabled(false);
        spTriangleRadioButton.setSelected(false);
        spNoEvoRadioButton.setVisible(true);
        spNoEvoRadioButton.setEnabled(false);
        spNoEvoRadioButton.setSelected(false);
        for (int i = 0; i < 3; i++) {
            spFilterSlotLabels[i].setVisible(true);
            spFilterSlotLabels[i].setEnabled(false);
            spFilterTypeCombos[i].setVisible(true);
            spFilterTypeCombos[i].setEnabled(false);
            spFilterTypeCombos[i].setModel(new DefaultComboBoxModel<>(new ComboOption[] { new ComboOption(0, bundle.getString("GUI.spFilterType.any")) }));
            spFilterTypeCombos[i].setSelectedIndex(0);
            spFilterGenCombos[i].setVisible(true);
            spFilterGenCombos[i].setEnabled(false);
            spFilterGenCombos[i].setModel(new DefaultComboBoxModel<>(new ComboOption[] { new ComboOption(0, bundle.getString("GUI.spFilterGen.any")) }));
            spFilterGenCombos[i].setSelectedIndex(0);
            spFilterEvoCombos[i].setVisible(true);
            spFilterEvoCombos[i].setEnabled(false);
            spFilterEvoCombos[i].setSelectedIndex(0);
        }
        spComboBox1.setVisible(true);
        spComboBox1.setEnabled(false);
        spComboBox1.setSelectedIndex(0);
        spComboBox1.setModel(new DefaultComboBoxModel<>(new String[] { "--" }));
        spComboBox2.setVisible(true);
        spComboBox2.setEnabled(false);
        spComboBox2.setSelectedIndex(0);
        spComboBox2.setModel(new DefaultComboBoxModel<>(new String[] { "--" }));
        spComboBox3.setVisible(true);
        spComboBox3.setEnabled(false);
        spComboBox3.setSelectedIndex(0);
        spComboBox3.setModel(new DefaultComboBoxModel<>(new String[] { "--" }));
        spRandomizeStarterHeldItemsCheckBox.setVisible(true);
        spRandomizeStarterHeldItemsCheckBox.setEnabled(false);
        spRandomizeStarterHeldItemsCheckBox.setSelected(false);
        spBanBadItemsCheckBox.setVisible(true);
        spBanBadItemsCheckBox.setEnabled(false);
        spBanBadItemsCheckBox.setSelected(false);
        spAllowAltFormesCheckBox.setVisible(true);
        spAllowAltFormesCheckBox.setEnabled(false);
        spAllowAltFormesCheckBox.setSelected(false);
        stpUnchangedRadioButton.setVisible(true);
        stpUnchangedRadioButton.setEnabled(false);
        stpUnchangedRadioButton.setSelected(false);
        stpSwapLegendariesSwapStandardsRadioButton.setVisible(true);
        stpSwapLegendariesSwapStandardsRadioButton.setEnabled(false);
        stpSwapLegendariesSwapStandardsRadioButton.setSelected(false);
        stpRandomCompletelyRadioButton.setVisible(true);
        stpRandomCompletelyRadioButton.setEnabled(false);
        stpRandomCompletelyRadioButton.setSelected(false);
        stpRandomSimilarStrengthRadioButton.setVisible(true);
        stpRandomSimilarStrengthRadioButton.setEnabled(false);
        stpRandomSimilarStrengthRadioButton.setSelected(false);
        stpPercentageLevelModifierCheckBox.setVisible(true);
        stpPercentageLevelModifierCheckBox.setEnabled(false);
        stpPercentageLevelModifierCheckBox.setSelected(false);
        stpPercentageLevelModifierSlider.setVisible(true);
        stpPercentageLevelModifierSlider.setEnabled(false);
        stpPercentageLevelModifierSlider.setValue(0);
        stpLimitMainGameLegendariesCheckBox.setVisible(true);
        stpLimitMainGameLegendariesCheckBox.setEnabled(false);
        stpLimitMainGameLegendariesCheckBox.setSelected(false);
        stpRandomize600BSTCheckBox.setVisible(true);
        stpRandomize600BSTCheckBox.setEnabled(false);
        stpRandomize600BSTCheckBox.setSelected(false);
        stpAllowAltFormesCheckBox.setVisible(true);
        stpAllowAltFormesCheckBox.setEnabled(false);
        stpAllowAltFormesCheckBox.setSelected(false);
        stpSwapMegaEvosCheckBox.setVisible(true);
        stpSwapMegaEvosCheckBox.setEnabled(false);
        stpSwapMegaEvosCheckBox.setSelected(false);
        stpFixMusicCheckBox.setVisible(true);
        stpFixMusicCheckBox.setEnabled(false);
        stpFixMusicCheckBox.setSelected(false);
        igtUnchangedRadioButton.setVisible(true);
        igtUnchangedRadioButton.setEnabled(false);
        igtUnchangedRadioButton.setSelected(false);
        igtRandomizeGivenPokemonOnlyRadioButton.setVisible(true);
        igtRandomizeGivenPokemonOnlyRadioButton.setEnabled(false);
        igtRandomizeGivenPokemonOnlyRadioButton.setSelected(false);
        igtRandomizeBothRequestedGivenRadioButton.setVisible(true);
        igtRandomizeBothRequestedGivenRadioButton.setEnabled(false);
        igtRandomizeBothRequestedGivenRadioButton.setSelected(false);
        igtRandomizeNicknamesCheckBox.setVisible(true);
        igtRandomizeNicknamesCheckBox.setEnabled(false);
        igtRandomizeNicknamesCheckBox.setSelected(false);
        igtRandomizeOTsCheckBox.setVisible(true);
        igtRandomizeOTsCheckBox.setEnabled(false);
        igtRandomizeOTsCheckBox.setSelected(false);
        igtRandomizeIVsCheckBox.setVisible(true);
        igtRandomizeIVsCheckBox.setEnabled(false);
        igtRandomizeIVsCheckBox.setSelected(false);
        igtRandomizeItemsCheckBox.setVisible(true);
        igtRandomizeItemsCheckBox.setEnabled(false);
        igtRandomizeItemsCheckBox.setSelected(false);
        mdRandomizeMovePowerCheckBox.setVisible(true);
        mdRandomizeMovePowerCheckBox.setEnabled(false);
        mdRandomizeMovePowerCheckBox.setSelected(false);
        mdRandomizeMoveAccuracyCheckBox.setVisible(true);
        mdRandomizeMoveAccuracyCheckBox.setEnabled(false);
        mdRandomizeMoveAccuracyCheckBox.setSelected(false);
        mdRandomizeMovePPCheckBox.setVisible(true);
        mdRandomizeMovePPCheckBox.setEnabled(false);
        mdRandomizeMovePPCheckBox.setSelected(false);
        mdRandomizeMoveTypesCheckBox.setVisible(true);
        mdRandomizeMoveTypesCheckBox.setEnabled(false);
        mdRandomizeMoveTypesCheckBox.setSelected(false);
        mdRandomizeMoveCategoryCheckBox.setVisible(true);
        mdRandomizeMoveCategoryCheckBox.setEnabled(false);
        mdRandomizeMoveCategoryCheckBox.setSelected(false);
        mdUpdateMovesCheckBox.setVisible(true);
        mdUpdateMovesCheckBox.setEnabled(false);
        mdUpdateMovesCheckBox.setSelected(false);
        mdUpdateComboBox.setVisible(true);
        mdUpdateComboBox.setEnabled(false);
        mdUpdateComboBox.setSelectedIndex(0);
        mdUpdateComboBox.setModel(new DefaultComboBoxModel<>(new String[] { "--" }));
        pmsUnchangedRadioButton.setVisible(true);
        pmsUnchangedRadioButton.setEnabled(false);
        pmsUnchangedRadioButton.setSelected(false);
        pmsRandomPreferringSameTypeRadioButton.setVisible(true);
        pmsRandomPreferringSameTypeRadioButton.setEnabled(false);
        pmsRandomPreferringSameTypeRadioButton.setSelected(false);
        pmsRandomCompletelyRadioButton.setVisible(true);
        pmsRandomCompletelyRadioButton.setEnabled(false);
        pmsRandomCompletelyRadioButton.setSelected(false);
        pmsMetronomeOnlyModeRadioButton.setVisible(true);
        pmsMetronomeOnlyModeRadioButton.setEnabled(false);
        pmsMetronomeOnlyModeRadioButton.setSelected(false);
        pmsGuaranteedLevel1MovesCheckBox.setVisible(true);
        pmsGuaranteedLevel1MovesCheckBox.setEnabled(false);
        pmsGuaranteedLevel1MovesCheckBox.setSelected(false);
        pmsReorderDamagingMovesCheckBox.setVisible(true);
        pmsReorderDamagingMovesCheckBox.setEnabled(false);
        pmsReorderDamagingMovesCheckBox.setSelected(false);
        pmsNoGameBreakingMovesCheckBox.setVisible(true);
        pmsNoGameBreakingMovesCheckBox.setEnabled(false);
        pmsNoGameBreakingMovesCheckBox.setSelected(false);
        pmsForceGoodDamagingCheckBox.setVisible(true);
        pmsForceGoodDamagingCheckBox.setEnabled(false);
        pmsForceGoodDamagingCheckBox.setSelected(false);
        pmsGuaranteedLevel1MovesSlider.setVisible(true);
        pmsGuaranteedLevel1MovesSlider.setEnabled(false);
        pmsGuaranteedLevel1MovesSlider.setValue(pmsGuaranteedLevel1MovesSlider.getMinimum());
        pmsForceGoodDamagingSlider.setVisible(true);
        pmsForceGoodDamagingSlider.setEnabled(false);
        pmsForceGoodDamagingSlider.setValue(pmsForceGoodDamagingSlider.getMinimum());
        pmsEvolutionMovesCheckBox.setVisible(true);
        pmsEvolutionMovesCheckBox.setEnabled(false);
        pmsEvolutionMovesCheckBox.setSelected(false);
        pmsEarlyGameMoveSafetyCheckBox.setVisible(true);
        pmsEarlyGameMoveSafetyCheckBox.setEnabled(false);
        pmsEarlyGameMoveSafetyCheckBox.setSelected(false);
        tpComboBox.setVisible(true);
        tpComboBox.setEnabled(false);
        tpComboBox.setModel(new DefaultComboBoxModel<>(new String[] { "Unchanged" }));
        tpRivalCarriesStarterCheckBox.setVisible(true);
        tpRivalCarriesStarterCheckBox.setEnabled(false);
        tpRivalCarriesStarterCheckBox.setSelected(false);
        tpSimilarStrengthCheckBox.setVisible(true);
        tpSimilarStrengthCheckBox.setEnabled(false);
        tpSimilarStrengthCheckBox.setSelected(false);
        tpWeightTypesCheckBox.setVisible(true);
        tpWeightTypesCheckBox.setEnabled(false);
        tpWeightTypesCheckBox.setSelected(false);
        tpDontUseLegendariesCheckBox.setVisible(true);
        tpDontUseLegendariesCheckBox.setEnabled(false);
        tpDontUseLegendariesCheckBox.setSelected(false);
        tpNoEarlyWonderGuardCheckBox.setVisible(true);
        tpNoEarlyWonderGuardCheckBox.setEnabled(false);
        tpNoEarlyWonderGuardCheckBox.setSelected(false);
        tpRandomizeTrainerNamesCheckBox.setVisible(true);
        tpRandomizeTrainerNamesCheckBox.setEnabled(false);
        tpRandomizeTrainerNamesCheckBox.setSelected(false);
        tpRandomizeTrainerClassNamesCheckBox.setVisible(true);
        tpRandomizeTrainerClassNamesCheckBox.setEnabled(false);
        tpRandomizeTrainerClassNamesCheckBox.setSelected(false);
        tpForceFullyEvolvedAtCheckBox.setVisible(true);
        tpForceFullyEvolvedAtCheckBox.setEnabled(false);
        tpForceFullyEvolvedAtCheckBox.setSelected(false);
        tpForceFullyEvolvedAtSlider.setVisible(true);
        tpForceFullyEvolvedAtSlider.setEnabled(false);
        tpForceFullyEvolvedAtSlider.setValue(tpForceFullyEvolvedAtSlider.getMinimum());
        tpPercentageLevelModifierSlider.setVisible(true);
        tpPercentageLevelModifierSlider.setEnabled(false);
        tpPercentageLevelModifierSlider.setValue(0);
        tpPercentageLevelModifierCheckBox.setVisible(true);
        tpPercentageLevelModifierCheckBox.setEnabled(false);
        tpPercentageLevelModifierCheckBox.setSelected(false);

        tpEliteFourUniquePokemonCheckBox.setVisible(true);
        tpEliteFourUniquePokemonCheckBox.setEnabled(false);
        tpEliteFourUniquePokemonCheckBox.setSelected(false);
        tpEliteFourUniquePokemonSpinner.setVisible(true);
        tpEliteFourUniquePokemonSpinner.setEnabled(false);
        tpEliteFourUniquePokemonSpinner.setValue(1);

        tpAllowAlternateFormesCheckBox.setVisible(true);
        tpAllowAlternateFormesCheckBox.setEnabled(false);
        tpAllowAlternateFormesCheckBox.setSelected(false);
        tpSwapMegaEvosCheckBox.setVisible(true);
        tpSwapMegaEvosCheckBox.setEnabled(false);
        tpSwapMegaEvosCheckBox.setSelected(false);
        tpDoubleBattleModeCheckBox.setVisible(true);
        tpDoubleBattleModeCheckBox.setEnabled(false);
        tpDoubleBattleModeCheckBox.setSelected(false);
        tpBossTrainersCheckBox.setVisible(true);
        tpBossTrainersCheckBox.setEnabled(false);
        tpBossTrainersCheckBox.setSelected(false);
        tpImportantTrainersCheckBox.setVisible(true);
        tpImportantTrainersCheckBox.setEnabled(false);
        tpImportantTrainersCheckBox.setSelected(false);
        tpRegularTrainersCheckBox.setVisible(true);
        tpRegularTrainersCheckBox.setEnabled(false);
        tpRegularTrainersCheckBox.setSelected(false);
        tpBossTrainersSpinner.setVisible(true);
        tpBossTrainersSpinner.setEnabled(false);
        tpBossTrainersSpinner.setValue(1);
        tpImportantTrainersSpinner.setVisible(true);
        tpImportantTrainersSpinner.setEnabled(false);
        tpImportantTrainersSpinner.setValue(1);
        tpRegularTrainersSpinner.setVisible(true);
        tpRegularTrainersSpinner.setEnabled(false);
        tpRegularTrainersSpinner.setValue(1);
        tpAdditionalPokemonForLabel.setVisible(true);
        tpHeldItemsLabel.setVisible(true);
        tpBossTrainersItemsCheckBox.setVisible(true);
        tpBossTrainersItemsCheckBox.setEnabled(false);
        tpBossTrainersItemsCheckBox.setSelected(false);
        tpImportantTrainersItemsCheckBox.setVisible(true);
        tpImportantTrainersItemsCheckBox.setEnabled(false);
        tpImportantTrainersItemsCheckBox.setSelected(false);
        tpRegularTrainersItemsCheckBox.setVisible(true);
        tpRegularTrainersItemsCheckBox.setEnabled(false);
        tpRegularTrainersItemsCheckBox.setSelected(false);
        tpConsumableItemsOnlyCheckBox.setVisible(true);
        tpConsumableItemsOnlyCheckBox.setEnabled(false);
        tpConsumableItemsOnlyCheckBox.setSelected(false);
        tpSensibleItemsCheckBox.setVisible(true);
        tpSensibleItemsCheckBox.setEnabled(false);
        tpSensibleItemsCheckBox.setSelected(false);
        tpHighestLevelGetsItemCheckBox.setVisible(true);
        tpHighestLevelGetsItemCheckBox.setEnabled(false);
        tpHighestLevelGetsItemCheckBox.setSelected(false);
        tpRandomShinyTrainerPokemonCheckBox.setVisible(true);
        tpRandomShinyTrainerPokemonCheckBox.setEnabled(false);
        tpBetterMovesetsCheckBox.setVisible(true);
        tpBetterMovesetsCheckBox.setEnabled(false);
        tpBetterMovesetsCheckBox.setSelected(false);
        tpKeepLegendariesSeparateCheckBox.setVisible(true);
        tpKeepLegendariesSeparateCheckBox.setEnabled(false);
        tpKeepLegendariesSeparateCheckBox.setSelected(false);
        tpEvoStageLabel.setVisible(true);
        tpEvoStageLabel.setEnabled(false);
        tpEvoStageComboBox.setVisible(true);
        tpEvoStageComboBox.setEnabled(false);
        if (tpEvoStageComboBox.getItemCount() > 0) {
            tpEvoStageComboBox.setSelectedIndex(0);
        }
        totpPanel.setVisible(true);
        totpAllyPanel.setVisible(true);
        totpAuraPanel.setVisible(true);
        totpUnchangedRadioButton.setVisible(true);
        totpUnchangedRadioButton.setEnabled(false);
        totpUnchangedRadioButton.setSelected(true);
        totpRandomRadioButton.setVisible(true);
        totpRandomRadioButton.setEnabled(false);
        totpRandomRadioButton.setSelected(false);
        totpRandomSimilarStrengthRadioButton.setVisible(true);
        totpRandomSimilarStrengthRadioButton.setEnabled(false);
        totpRandomSimilarStrengthRadioButton.setSelected(false);
        totpAllyUnchangedRadioButton.setVisible(true);
        totpAllyUnchangedRadioButton.setEnabled(false);
        totpAllyUnchangedRadioButton.setSelected(true);
        totpAllyRandomRadioButton.setVisible(true);
        totpAllyRandomRadioButton.setEnabled(false);
        totpAllyRandomRadioButton.setSelected(false);
        totpAllyRandomSimilarStrengthRadioButton.setVisible(true);
        totpAllyRandomSimilarStrengthRadioButton.setEnabled(false);
        totpAllyRandomSimilarStrengthRadioButton.setSelected(false);
        totpAuraUnchangedRadioButton.setVisible(true);
        totpAuraUnchangedRadioButton.setEnabled(false);
        totpAuraUnchangedRadioButton.setSelected(true);
        totpAuraRandomRadioButton.setVisible(true);
        totpAuraRandomRadioButton.setEnabled(false);
        totpAuraRandomRadioButton.setSelected(false);
        totpAuraRandomSameStrengthRadioButton.setVisible(true);
        totpAuraRandomSameStrengthRadioButton.setEnabled(false);
        totpAuraRandomSameStrengthRadioButton.setSelected(false);
        totpPercentageLevelModifierCheckBox.setVisible(true);
        totpPercentageLevelModifierCheckBox.setEnabled(false);
        totpPercentageLevelModifierCheckBox.setSelected(false);
        totpPercentageLevelModifierSlider.setVisible(true);
        totpPercentageLevelModifierSlider.setEnabled(false);
        totpPercentageLevelModifierSlider.setValue(0);
        totpRandomizeHeldItemsCheckBox.setVisible(true);
        totpRandomizeHeldItemsCheckBox.setEnabled(false);
        totpRandomizeHeldItemsCheckBox.setSelected(false);
        totpAllowAltFormesCheckBox.setVisible(true);
        totpAllowAltFormesCheckBox.setEnabled(false);
        totpAllowAltFormesCheckBox.setSelected(false);
        totpKeepLegendariesSeparateCheckBox.setVisible(true);
        totpKeepLegendariesSeparateCheckBox.setEnabled(false);
        totpKeepLegendariesSeparateCheckBox.setSelected(false);
        totpEvoStageLabel.setVisible(true);
        totpEvoStageLabel.setEnabled(false);
        totpEvoStageComboBox.setVisible(true);
        totpEvoStageComboBox.setEnabled(false);
        if (totpEvoStageComboBox.getItemCount() > 0) {
            totpEvoStageComboBox.setSelectedIndex(0);
        }
        wpUnchangedRadioButton.setVisible(true);
        wpUnchangedRadioButton.setEnabled(false);
        wpUnchangedRadioButton.setSelected(false);
        wpRandomRadioButton.setVisible(true);
        wpRandomRadioButton.setEnabled(false);
        wpRandomRadioButton.setSelected(false);
        wpArea1To1RadioButton.setVisible(true);
        wpArea1To1RadioButton.setEnabled(false);
        wpArea1To1RadioButton.setSelected(false);
        wpGlobal1To1RadioButton.setVisible(true);
        wpGlobal1To1RadioButton.setEnabled(false);
        wpGlobal1To1RadioButton.setSelected(false);
        wpARNoneRadioButton.setVisible(true);
        wpARNoneRadioButton.setEnabled(false);
        wpARNoneRadioButton.setSelected(false);
        wpARSimilarStrengthRadioButton.setVisible(true);
        wpARSimilarStrengthRadioButton.setEnabled(false);
        wpARSimilarStrengthRadioButton.setSelected(false);
        wpARCatchEmAllModeRadioButton.setVisible(true);
        wpARCatchEmAllModeRadioButton.setEnabled(false);
        wpARCatchEmAllModeRadioButton.setSelected(false);
        wpARTypeThemeAreasRadioButton.setVisible(true);
        wpARTypeThemeAreasRadioButton.setEnabled(false);
        wpARTypeThemeAreasRadioButton.setSelected(false);
        wpUseTimeBasedEncountersCheckBox.setVisible(true);
        wpUseTimeBasedEncountersCheckBox.setEnabled(false);
        wpUseTimeBasedEncountersCheckBox.setSelected(false);
        wpDontUseLegendariesCheckBox.setVisible(true);
        wpDontUseLegendariesCheckBox.setEnabled(false);
        wpDontUseLegendariesCheckBox.setSelected(false);
        wpSetMinimumCatchRateCheckBox.setVisible(true);
        wpSetMinimumCatchRateCheckBox.setEnabled(false);
        wpSetMinimumCatchRateCheckBox.setSelected(false);
        wpRandomizeHeldItemsCheckBox.setVisible(true);
        wpRandomizeHeldItemsCheckBox.setEnabled(false);
        wpRandomizeHeldItemsCheckBox.setSelected(false);
        wpBanBadItemsCheckBox.setVisible(true);
        wpBanBadItemsCheckBox.setEnabled(false);
        wpBanBadItemsCheckBox.setSelected(false);
        wpBalanceShakingGrassPokemonCheckBox.setVisible(true);
        wpBalanceShakingGrassPokemonCheckBox.setEnabled(false);
        wpBalanceShakingGrassPokemonCheckBox.setSelected(false);
        wpPercentageLevelModifierCheckBox.setVisible(true);
        wpPercentageLevelModifierCheckBox.setEnabled(false);
        wpPercentageLevelModifierCheckBox.setSelected(false);
        wpPercentageLevelModifierSlider.setVisible(true);
        wpPercentageLevelModifierSlider.setEnabled(false);
        wpPercentageLevelModifierSlider.setValue(0);
        wpSetMinimumCatchRateSlider.setVisible(true);
        wpSetMinimumCatchRateSlider.setEnabled(false);
        wpSetMinimumCatchRateSlider.setValue(wpSetMinimumCatchRateSlider.getMinimum());
        wpAllowAltFormesCheckBox.setVisible(true);
        wpAllowAltFormesCheckBox.setEnabled(false);
        wpAllowAltFormesCheckBox.setSelected(false);
        wpKeepLegendariesSeparateCheckBox.setVisible(true);
        wpKeepLegendariesSeparateCheckBox.setEnabled(false);
        wpKeepLegendariesSeparateCheckBox.setSelected(false);
        wpEvoStageLabel.setVisible(true);
        wpEvoStageLabel.setEnabled(false);
        wpEvoStageComboBox.setVisible(true);
        wpEvoStageComboBox.setEnabled(false);
        wpEvoStageComboBox.setSelectedIndex(0);
        tmUnchangedRadioButton.setVisible(true);
        tmUnchangedRadioButton.setEnabled(false);
        tmUnchangedRadioButton.setSelected(false);
        tmRandomRadioButton.setVisible(true);
        tmRandomRadioButton.setEnabled(false);
        tmRandomRadioButton.setSelected(false);
        tmNoGameBreakingMovesCheckBox.setVisible(true);
        tmNoGameBreakingMovesCheckBox.setEnabled(false);
        tmNoGameBreakingMovesCheckBox.setSelected(false);
        tmFullHMCompatibilityCheckBox.setVisible(true);
        tmFullHMCompatibilityCheckBox.setEnabled(false);
        tmFullHMCompatibilityCheckBox.setSelected(false);
        tmLevelupMoveSanityCheckBox.setVisible(true);
        tmLevelupMoveSanityCheckBox.setEnabled(false);
        tmLevelupMoveSanityCheckBox.setSelected(false);
        tmKeepFieldMoveTMsCheckBox.setVisible(true);
        tmKeepFieldMoveTMsCheckBox.setEnabled(false);
        tmKeepFieldMoveTMsCheckBox.setSelected(false);
        tmForceGoodDamagingCheckBox.setVisible(true);
        tmForceGoodDamagingCheckBox.setEnabled(false);
        tmForceGoodDamagingCheckBox.setSelected(false);
        tmForceGoodDamagingSlider.setVisible(true);
        tmForceGoodDamagingSlider.setEnabled(false);
        tmForceGoodDamagingSlider.setValue(tmForceGoodDamagingSlider.getMinimum());
        tmFollowEvolutionsCheckBox.setVisible(true);
        tmFollowEvolutionsCheckBox.setEnabled(false);
        tmFollowEvolutionsCheckBox.setSelected(false);
        thcUnchangedRadioButton.setVisible(true);
        thcUnchangedRadioButton.setEnabled(false);
        thcUnchangedRadioButton.setSelected(false);
        thcRandomPreferSameTypeRadioButton.setVisible(true);
        thcRandomPreferSameTypeRadioButton.setEnabled(false);
        thcRandomPreferSameTypeRadioButton.setSelected(false);
        thcRandomCompletelyRadioButton.setVisible(true);
        thcRandomCompletelyRadioButton.setEnabled(false);
        thcRandomCompletelyRadioButton.setSelected(false);
        thcFullCompatibilityRadioButton.setVisible(true);
        thcFullCompatibilityRadioButton.setEnabled(false);
        thcFullCompatibilityRadioButton.setSelected(false);
        mtUnchangedRadioButton.setVisible(true);
        mtUnchangedRadioButton.setEnabled(false);
        mtUnchangedRadioButton.setSelected(false);
        mtRandomRadioButton.setVisible(true);
        mtRandomRadioButton.setEnabled(false);
        mtRandomRadioButton.setSelected(false);
        mtNoGameBreakingMovesCheckBox.setVisible(true);
        mtNoGameBreakingMovesCheckBox.setEnabled(false);
        mtNoGameBreakingMovesCheckBox.setSelected(false);
        mtLevelupMoveSanityCheckBox.setVisible(true);
        mtLevelupMoveSanityCheckBox.setEnabled(false);
        mtLevelupMoveSanityCheckBox.setSelected(false);
        mtKeepFieldMoveTutorsCheckBox.setVisible(true);
        mtKeepFieldMoveTutorsCheckBox.setEnabled(false);
        mtKeepFieldMoveTutorsCheckBox.setSelected(false);
        mtForceGoodDamagingCheckBox.setVisible(true);
        mtForceGoodDamagingCheckBox.setEnabled(false);
        mtForceGoodDamagingCheckBox.setSelected(false);
        mtForceGoodDamagingSlider.setVisible(true);
        mtForceGoodDamagingSlider.setEnabled(false);
        mtForceGoodDamagingSlider.setValue(mtForceGoodDamagingSlider.getMinimum());
        mtFollowEvolutionsCheckBox.setVisible(true);
        mtFollowEvolutionsCheckBox.setEnabled(false);
        mtFollowEvolutionsCheckBox.setSelected(false);
        mtcUnchangedRadioButton.setVisible(true);
        mtcUnchangedRadioButton.setEnabled(false);
        mtcUnchangedRadioButton.setSelected(false);
        mtcRandomPreferSameTypeRadioButton.setVisible(true);
        mtcRandomPreferSameTypeRadioButton.setEnabled(false);
        mtcRandomPreferSameTypeRadioButton.setSelected(false);
        mtcRandomCompletelyRadioButton.setVisible(true);
        mtcRandomCompletelyRadioButton.setEnabled(false);
        mtcRandomCompletelyRadioButton.setSelected(false);
        mtcFullCompatibilityRadioButton.setVisible(true);
        mtcFullCompatibilityRadioButton.setEnabled(false);
        mtcFullCompatibilityRadioButton.setSelected(false);
        fiUnchangedRadioButton.setVisible(true);
        fiUnchangedRadioButton.setEnabled(false);
        fiUnchangedRadioButton.setSelected(false);
        fiShuffleRadioButton.setVisible(true);
        fiShuffleRadioButton.setEnabled(false);
        fiShuffleRadioButton.setSelected(false);
        fiRandomRadioButton.setVisible(true);
        fiRandomRadioButton.setEnabled(false);
        fiRandomRadioButton.setSelected(false);
        fiRandomEvenDistributionRadioButton.setVisible(true);
        fiRandomEvenDistributionRadioButton.setEnabled(false);
        fiRandomEvenDistributionRadioButton.setSelected(false);
        fiBanBadItemsCheckBox.setVisible(true);
        fiBanBadItemsCheckBox.setEnabled(false);
        fiBanBadItemsCheckBox.setSelected(false);
        shUnchangedRadioButton.setVisible(true);
        shUnchangedRadioButton.setEnabled(false);
        shUnchangedRadioButton.setSelected(false);
        shShuffleRadioButton.setVisible(true);
        shShuffleRadioButton.setEnabled(false);
        shShuffleRadioButton.setSelected(false);
        shRandomRadioButton.setVisible(true);
        shRandomRadioButton.setEnabled(false);
        shRandomRadioButton.setSelected(false);
        shBanOverpoweredShopItemsCheckBox.setVisible(true);
        shBanOverpoweredShopItemsCheckBox.setEnabled(false);
        shBanOverpoweredShopItemsCheckBox.setSelected(false);
        shBanBadItemsCheckBox.setVisible(true);
        shBanBadItemsCheckBox.setEnabled(false);
        shBanBadItemsCheckBox.setSelected(false);
        shBanRegularShopItemsCheckBox.setVisible(true);
        shBanRegularShopItemsCheckBox.setEnabled(false);
        shBanRegularShopItemsCheckBox.setSelected(false);
        shBalanceShopItemPricesCheckBox.setVisible(true);
        shBalanceShopItemPricesCheckBox.setEnabled(false);
        shBalanceShopItemPricesCheckBox.setSelected(false);
        shGuaranteeEvolutionItemsCheckBox.setVisible(true);
        shGuaranteeEvolutionItemsCheckBox.setEnabled(false);
        shGuaranteeEvolutionItemsCheckBox.setSelected(false);
        shGuaranteeXItemsCheckBox.setVisible(true);
        shGuaranteeXItemsCheckBox.setEnabled(false);
        shGuaranteeXItemsCheckBox.setSelected(false);
        shGuaranteeTMItemsCheckBox.setVisible(true);
        shGuaranteeTMItemsCheckBox.setEnabled(false);
        shGuaranteeTMItemsCheckBox.setSelected(false);
        puUnchangedRadioButton.setVisible(true);
        puUnchangedRadioButton.setEnabled(false);
        puUnchangedRadioButton.setSelected(false);
        puRandomRadioButton.setVisible(true);
        puRandomRadioButton.setEnabled(false);
        puRandomRadioButton.setSelected(false);
        puBanBadItemsCheckBox.setVisible(true);
        puBanBadItemsCheckBox.setEnabled(false);
        puBanBadItemsCheckBox.setSelected(false);
        miscBWExpPatchCheckBox.setVisible(true);
        miscBWExpPatchCheckBox.setEnabled(false);
        miscBWExpPatchCheckBox.setSelected(false);
        miscNerfXAccuracyCheckBox.setVisible(true);
        miscNerfXAccuracyCheckBox.setEnabled(false);
        miscNerfXAccuracyCheckBox.setSelected(false);
        miscFixCritRateCheckBox.setVisible(true);
        miscFixCritRateCheckBox.setEnabled(false);
        miscFixCritRateCheckBox.setSelected(false);
        miscFastestTextCheckBox.setVisible(true);
        miscFastestTextCheckBox.setEnabled(false);
        miscFastestTextCheckBox.setSelected(false);
        miscRunningShoesIndoorsCheckBox.setVisible(true);
        miscRunningShoesIndoorsCheckBox.setEnabled(false);
        miscRunningShoesIndoorsCheckBox.setSelected(false);
        miscRandomizePCPotionCheckBox.setVisible(true);
        miscRandomizePCPotionCheckBox.setEnabled(false);
        miscRandomizePCPotionCheckBox.setSelected(false);
        miscAllowPikachuEvolutionCheckBox.setVisible(true);
        miscAllowPikachuEvolutionCheckBox.setEnabled(false);
        miscAllowPikachuEvolutionCheckBox.setSelected(false);
        miscGiveNationalDexAtCheckBox.setVisible(true);
        miscGiveNationalDexAtCheckBox.setEnabled(false);
        miscGiveNationalDexAtCheckBox.setSelected(false);
        miscUpdateTypeEffectivenessCheckBox.setVisible(true);
        miscUpdateTypeEffectivenessCheckBox.setEnabled(false);
        miscUpdateTypeEffectivenessCheckBox.setSelected(false);
        miscLowerCasePokemonNamesCheckBox.setVisible(true);
        miscLowerCasePokemonNamesCheckBox.setEnabled(false);
        miscLowerCasePokemonNamesCheckBox.setSelected(false);
        miscRandomizeCatchingTutorialCheckBox.setVisible(true);
        miscRandomizeCatchingTutorialCheckBox.setEnabled(false);
        miscRandomizeCatchingTutorialCheckBox.setSelected(false);
        miscBanLuckyEggCheckBox.setVisible(true);
        miscBanLuckyEggCheckBox.setEnabled(false);
        miscBanLuckyEggCheckBox.setSelected(false);
        miscNoFreeLuckyEggCheckBox.setVisible(true);
        miscNoFreeLuckyEggCheckBox.setEnabled(false);
        miscNoFreeLuckyEggCheckBox.setSelected(false);
        miscBanBigMoneyManiacCheckBox.setVisible(true);
        miscBanBigMoneyManiacCheckBox.setEnabled(false);
        miscBanBigMoneyManiacCheckBox.setSelected(false);
        mtNoExistLabel.setVisible(false);
        mtNoneAvailableLabel.setVisible(false);

        liveTweaksPanel.setVisible(false);
        miscTweaksPanel.setVisible(true);
    }

    private void romLoaded() {

        try {
            int pokemonGeneration = romHandler.generationOfPokemon();

            setRomNameLabel();
            romCodeLabel.setText(romHandler.getROMCode());
            romSupportLabel.setText(bundle.getString("GUI.romSupportPrefix") + " "
                    + this.romHandler.getSupportLevel());

            if (!romHandler.isRomValid()) {
                romNameLabel.setForeground(Color.RED);
                romCodeLabel.setForeground(Color.RED);
                romSupportLabel.setForeground(Color.RED);
                romSupportLabel.setText("<html>" + bundle.getString("GUI.romSupportPrefix") + " <b>Unofficial ROM</b>");
                showInvalidRomPopup();
            } else {
                romNameLabel.setForeground(Color.BLACK);
                romCodeLabel.setForeground(Color.BLACK);
                romSupportLabel.setForeground(Color.BLACK);
            }

            limitPokemonCheckBox.setVisible(true);
            limitPokemonCheckBox.setEnabled(true);
            limitPokemonButton.setVisible(true);

            noIrregularAltFormesCheckBox.setVisible(pokemonGeneration >= 4);
            noIrregularAltFormesCheckBox.setEnabled(pokemonGeneration >= 4);

            raceModeCheckBox.setEnabled(true);
            genExportLevelCapsCheckBox.setEnabled(true);
            genExportLevelCapsCheckBox.setSelected(false);
            genPresetComboBox.setEnabled(true);
            genPresetComboBox.setSelectedIndex(0);
            genPresetApplyButton.setEnabled(true);

            boolean supportsIntro = romHandler.supportsIntroPokemonSelection();
            genIntroPanel.setVisible(supportsIntro);
            genIntroModComboBox.setEnabled(supportsIntro);
            if (supportsIntro) {
                selectOptionValue(genIntroModComboBox, Settings.IntroPokemonMod.RANDOM.ordinal());
            }
            genIntroCustomComboBox.setEnabled(false);

            loadSettingsButton.setEnabled(true);
            saveSettingsButton.setEnabled(true);

            // Pokemon Traits

            // Pokemon Base Statistics
            pbsUnchangedRadioButton.setEnabled(true);
            pbsUnchangedRadioButton.setSelected(true);
            pbsShuffleRadioButton.setEnabled(true);
            pbsRandomRadioButton.setEnabled(true);

            pbsStandardizeEXPCurvesCheckBox.setEnabled(true);
            pbsLegendariesSlowRadioButton.setSelected(true);
            pbsUpdateBaseStatsCheckBox.setEnabled(pokemonGeneration < GlobalConstants.HIGHEST_POKEMON_GEN);
            pbsFollowMegaEvosCheckBox.setVisible(romHandler.hasMegaEvolutions());
            pbsUpdateComboBox.setVisible(pokemonGeneration < 8);
            ExpCurve[] expCurves = getEXPCurvesForGeneration(pokemonGeneration);
            String[] expCurveNames = new String[expCurves.length];
            for (int i = 0; i < expCurves.length; i++) {
                expCurveNames[i] = expCurves[i].toString();
            }
            pbsEXPCurveComboBox.setModel(new DefaultComboBoxModel<>(expCurveNames));
            pbsEXPCurveComboBox.setSelectedIndex(0);

            // Pokemon Types
            ptUnchangedRadioButton.setEnabled(true);
            ptUnchangedRadioButton.setSelected(true);
            ptRandomFollowEvolutionsRadioButton.setEnabled(true);
            ptRandomCompletelyRadioButton.setEnabled(true);
            ptFollowMegaEvosCheckBox.setVisible(romHandler.hasMegaEvolutions());
            ptIsDualTypeCheckBox.setEnabled(false);

            // Pokemon Abilities
            if (pokemonGeneration >= 3) {
                paUnchangedRadioButton.setEnabled(true);
                paUnchangedRadioButton.setSelected(true);
                paRandomRadioButton.setEnabled(true);

                paAllowWonderGuardCheckBox.setEnabled(false);
                paFollowEvolutionsCheckBox.setEnabled(false);
                paTrappingAbilitiesCheckBox.setEnabled(false);
                paNegativeAbilitiesCheckBox.setEnabled(false);
                paBadAbilitiesCheckBox.setEnabled(false);
                paFollowMegaEvosCheckBox.setVisible(romHandler.hasMegaEvolutions());
                paWeighDuplicatesTogetherCheckBox.setEnabled(false);
                paEnsureTwoAbilitiesCheckbox.setEnabled(false);
            } else {
                pokemonAbilitiesPanel.setVisible(false);
            }

            // Pokemon Evolutions
            peUnchangedRadioButton.setEnabled(true);
            peUnchangedRadioButton.setSelected(true);
            peRandomRadioButton.setEnabled(true);
            peRandomEveryLevelRadioButton.setVisible(pokemonGeneration >= 3);
            peRandomEveryLevelRadioButton.setEnabled(pokemonGeneration >= 3);
            peChangeImpossibleEvosCheckBox.setEnabled(true);
            peMakeEvolutionsEasierCheckBox.setEnabled(true);
            peRemoveTimeBasedEvolutionsCheckBox.setEnabled(true);
            peAllowAltFormesCheckBox.setVisible(pokemonGeneration >= 7);

            // Starters, Statics & Trades

            // Starter Pokemon
            spUnchangedRadioButton.setEnabled(true);
            spUnchangedRadioButton.setSelected(true);

            spCustomRadioButton.setEnabled(true);
            spRandomCompletelyRadioButton.setEnabled(true);
            spRandomTwoEvosRadioButton.setEnabled(true);
            spSameTypeBaseRadioButton.setEnabled(true);
            spTriangleRadioButton.setEnabled(true);
            spNoEvoRadioButton.setEnabled(true);
            spCustomSetAllRandomButton.setEnabled(true);
            spAllowAltFormesCheckBox.setVisible(romHandler.hasStarterAltFormes());
            boolean showThirdStarter = !romHandler.isYellow();
            spComboBox3.setVisible(showThirdStarter);
            spFilterSlotLabels[2].setVisible(showThirdStarter);
            spFilterTypeCombos[2].setVisible(showThirdStarter);
            spFilterGenCombos[2].setVisible(showThirdStarter);
            spFilterEvoCombos[2].setVisible(showThirdStarter);
            populateDropdowns();

            boolean supportsStarterHeldItems = romHandler.supportsStarterHeldItems();
            spRandomizeStarterHeldItemsCheckBox.setEnabled(supportsStarterHeldItems);
            spRandomizeStarterHeldItemsCheckBox.setVisible(supportsStarterHeldItems);
            spBanBadItemsCheckBox.setEnabled(false);
            spBanBadItemsCheckBox.setVisible(supportsStarterHeldItems);

            stpUnchangedRadioButton.setEnabled(true);
            stpUnchangedRadioButton.setSelected(true);
            if (romHandler.canChangeStaticPokemon()) {
                stpSwapLegendariesSwapStandardsRadioButton.setEnabled(true);
                stpRandomCompletelyRadioButton.setEnabled(true);
                stpRandomSimilarStrengthRadioButton.setEnabled(true);
                stpLimitMainGameLegendariesCheckBox.setVisible(romHandler.hasMainGameLegendaries());
                stpLimitMainGameLegendariesCheckBox.setEnabled(false);
                stpAllowAltFormesCheckBox.setVisible(romHandler.hasStaticAltFormes());
                stpSwapMegaEvosCheckBox.setVisible(pokemonGeneration == 6 && !romHandler.forceSwapStaticMegaEvos());
                stpPercentageLevelModifierCheckBox.setVisible(true);
                stpPercentageLevelModifierCheckBox.setEnabled(true);
                stpPercentageLevelModifierSlider.setVisible(true);
                stpPercentageLevelModifierSlider.setEnabled(false);
                stpFixMusicCheckBox.setVisible(romHandler.hasStaticMusicFix());
                stpFixMusicCheckBox.setEnabled(false);
            } else {
                stpSwapLegendariesSwapStandardsRadioButton.setVisible(false);
                stpRandomCompletelyRadioButton.setVisible(false);
                stpRandomSimilarStrengthRadioButton.setVisible(false);
                stpRandomize600BSTCheckBox.setVisible(false);
                stpLimitMainGameLegendariesCheckBox.setVisible(false);
                stpPercentageLevelModifierCheckBox.setVisible(false);
                stpPercentageLevelModifierSlider.setVisible(false);
                stpFixMusicCheckBox.setVisible(false);
            }

            igtUnchangedRadioButton.setEnabled(true);
            igtUnchangedRadioButton.setSelected(true);
            igtRandomizeGivenPokemonOnlyRadioButton.setEnabled(true);
            igtRandomizeBothRequestedGivenRadioButton.setEnabled(true);

            igtRandomizeNicknamesCheckBox.setEnabled(false);
            igtRandomizeOTsCheckBox.setEnabled(false);
            igtRandomizeIVsCheckBox.setEnabled(false);
            igtRandomizeItemsCheckBox.setEnabled(false);

            if (pokemonGeneration == 1) {
                igtRandomizeOTsCheckBox.setVisible(false);
                igtRandomizeIVsCheckBox.setVisible(false);
                igtRandomizeItemsCheckBox.setVisible(false);
            }

            // Move Data
            mdRandomizeMovePowerCheckBox.setEnabled(true);
            mdRandomizeMoveAccuracyCheckBox.setEnabled(true);
            mdRandomizeMovePPCheckBox.setEnabled(true);
            mdRandomizeMoveTypesCheckBox.setEnabled(true);
            mdRandomizeMoveCategoryCheckBox.setEnabled(romHandler.hasPhysicalSpecialSplit());
            mdRandomizeMoveCategoryCheckBox.setVisible(romHandler.hasPhysicalSpecialSplit());
            mdUpdateMovesCheckBox.setEnabled(pokemonGeneration < 8);
            mdUpdateMovesCheckBox.setVisible(pokemonGeneration < 8);

            // Pokemon Movesets
            pmsUnchangedRadioButton.setEnabled(true);
            pmsUnchangedRadioButton.setSelected(true);
            pmsRandomPreferringSameTypeRadioButton.setEnabled(true);
            pmsRandomCompletelyRadioButton.setEnabled(true);
            pmsMetronomeOnlyModeRadioButton.setEnabled(true);

            pmsGuaranteedLevel1MovesCheckBox.setVisible(romHandler.supportsFourStartingMoves());
            pmsGuaranteedLevel1MovesSlider.setVisible(romHandler.supportsFourStartingMoves());
            pmsEvolutionMovesCheckBox.setVisible(pokemonGeneration >= 7);
            pmsEarlyGameMoveSafetyCheckBox.setEnabled(true);
            pmsEarlyGameMoveSafetyCheckBox.setSelected(false);

            tpComboBox.setEnabled(true);
            tpAllowAlternateFormesCheckBox.setVisible(romHandler.hasFunctionalFormes());
            tpForceFullyEvolvedAtCheckBox.setEnabled(true);
            tpPercentageLevelModifierCheckBox.setEnabled(true);
            tpSwapMegaEvosCheckBox.setVisible(romHandler.hasMegaEvolutions());
            tpDoubleBattleModeCheckBox.setVisible(pokemonGeneration >= 3);

            boolean additionalPokemonAvailable = pokemonGeneration >= 3;

            tpAdditionalPokemonForLabel.setVisible(additionalPokemonAvailable);
            tpBossTrainersCheckBox.setVisible(additionalPokemonAvailable);
            tpBossTrainersCheckBox.setEnabled(false);
            tpBossTrainersSpinner.setVisible(additionalPokemonAvailable);
            tpImportantTrainersCheckBox.setVisible(additionalPokemonAvailable);
            tpImportantTrainersCheckBox.setEnabled(false);
            tpImportantTrainersSpinner.setVisible(additionalPokemonAvailable);
            tpRegularTrainersCheckBox.setVisible(additionalPokemonAvailable);
            tpRegularTrainersCheckBox.setEnabled(false);
            tpRegularTrainersSpinner.setVisible(additionalPokemonAvailable);

            boolean trainersHeldItemSupport = pokemonGeneration >= 3;
            tpHeldItemsLabel.setVisible(trainersHeldItemSupport);
            tpBossTrainersItemsCheckBox.setVisible(trainersHeldItemSupport);
            tpBossTrainersItemsCheckBox.setEnabled(false);
            tpImportantTrainersItemsCheckBox.setVisible(trainersHeldItemSupport);
            tpImportantTrainersItemsCheckBox.setEnabled(false);
            tpRegularTrainersItemsCheckBox.setVisible(trainersHeldItemSupport);
            tpRegularTrainersItemsCheckBox.setEnabled(false);
            tpConsumableItemsOnlyCheckBox.setVisible(trainersHeldItemSupport);
            tpConsumableItemsOnlyCheckBox.setEnabled(false);
            tpSensibleItemsCheckBox.setVisible(trainersHeldItemSupport);
            tpSensibleItemsCheckBox.setEnabled(false);
            tpHighestLevelGetsItemCheckBox.setVisible(trainersHeldItemSupport);
            tpHighestLevelGetsItemCheckBox.setEnabled(false);

            tpEliteFourUniquePokemonCheckBox.setVisible(pokemonGeneration >= 3);
            tpEliteFourUniquePokemonSpinner.setVisible(pokemonGeneration >= 3);

            tpRandomizeTrainerNamesCheckBox.setEnabled(true);
            tpRandomizeTrainerClassNamesCheckBox.setEnabled(true);
            tpNoEarlyWonderGuardCheckBox.setVisible(pokemonGeneration >= 3);
            tpRandomShinyTrainerPokemonCheckBox.setVisible(pokemonGeneration >= 7);
            tpBetterMovesetsCheckBox.setVisible(pokemonGeneration >= 3);
            tpBetterMovesetsCheckBox.setEnabled(pokemonGeneration >= 3);
            tpKeepLegendariesSeparateCheckBox.setEnabled(false);
            tpKeepLegendariesSeparateCheckBox.setSelected(false);
            tpEvoStageLabel.setEnabled(false);
            tpEvoStageComboBox.setEnabled(false);
            tpEvoStageComboBox.setSelectedIndex(0);

            totpPanel.setVisible(pokemonGeneration == 7);
            if (totpPanel.isVisible()) {
                totpUnchangedRadioButton.setEnabled(true);
                totpRandomRadioButton.setEnabled(true);
                totpRandomSimilarStrengthRadioButton.setEnabled(true);

                totpAllyPanel.setVisible(pokemonGeneration == 7);
                totpAllyUnchangedRadioButton.setEnabled(true);
                totpAllyRandomRadioButton.setEnabled(true);
                totpAllyRandomSimilarStrengthRadioButton.setEnabled(true);

                totpAuraPanel.setVisible(pokemonGeneration == 7);
                totpAuraUnchangedRadioButton.setEnabled(true);
                totpAuraRandomRadioButton.setEnabled(true);
                totpAuraRandomSameStrengthRadioButton.setEnabled(true);

                totpRandomizeHeldItemsCheckBox.setEnabled(true);
                totpAllowAltFormesCheckBox.setEnabled(false);
                totpKeepLegendariesSeparateCheckBox.setEnabled(false);
                totpKeepLegendariesSeparateCheckBox.setSelected(false);
                totpEvoStageLabel.setEnabled(false);
                totpEvoStageComboBox.setEnabled(false);
                totpEvoStageComboBox.setSelectedIndex(0);
                totpPercentageLevelModifierCheckBox.setEnabled(true);
                totpPercentageLevelModifierSlider.setEnabled(false);
            }

            // Wild Pokemon
            wpUnchangedRadioButton.setEnabled(true);
            wpUnchangedRadioButton.setSelected(true);
            wpRandomRadioButton.setEnabled(true);
            wpArea1To1RadioButton.setEnabled(true);
            wpGlobal1To1RadioButton.setEnabled(true);

            wpARNoneRadioButton.setSelected(true);

            wpUseTimeBasedEncountersCheckBox.setVisible(romHandler.hasTimeBasedEncounters());
            wpSetMinimumCatchRateCheckBox.setEnabled(true);
            wpRandomizeHeldItemsCheckBox.setEnabled(true);
            wpRandomizeHeldItemsCheckBox.setVisible(pokemonGeneration != 1);
            wpBanBadItemsCheckBox.setVisible(pokemonGeneration != 1);
            wpBalanceShakingGrassPokemonCheckBox.setVisible(pokemonGeneration == 5);
            wpPercentageLevelModifierCheckBox.setEnabled(true);
            wpAllowAltFormesCheckBox.setVisible(romHandler.hasWildAltFormes());
            wpKeepLegendariesSeparateCheckBox.setEnabled(false);
            wpKeepLegendariesSeparateCheckBox.setSelected(false);
            wpEvoStageLabel.setEnabled(false);
            wpEvoStageComboBox.setEnabled(false);
            wpEvoStageComboBox.setSelectedIndex(0);

            tmUnchangedRadioButton.setEnabled(true);
            tmUnchangedRadioButton.setSelected(true);
            tmRandomRadioButton.setEnabled(true);
            tmFullHMCompatibilityCheckBox.setVisible(pokemonGeneration < 7);
            if (tmFullHMCompatibilityCheckBox.isVisible()) {
                tmFullHMCompatibilityCheckBox.setEnabled(true);
            }

            thcUnchangedRadioButton.setEnabled(true);
            thcUnchangedRadioButton.setSelected(true);
            thcRandomPreferSameTypeRadioButton.setEnabled(true);
            thcRandomCompletelyRadioButton.setEnabled(true);
            thcFullCompatibilityRadioButton.setEnabled(true);

            if (romHandler.hasMoveTutors()) {
                mtMovesPanel.setVisible(true);
                mtCompatPanel.setVisible(true);
                mtNoExistLabel.setVisible(false);

                mtUnchangedRadioButton.setEnabled(true);
                mtUnchangedRadioButton.setSelected(true);
                mtRandomRadioButton.setEnabled(true);

                mtcUnchangedRadioButton.setEnabled(true);
                mtcUnchangedRadioButton.setSelected(true);
                mtcRandomPreferSameTypeRadioButton.setEnabled(true);
                mtcRandomCompletelyRadioButton.setEnabled(true);
                mtcFullCompatibilityRadioButton.setEnabled(true);
            } else {
                mtMovesPanel.setVisible(false);
                mtCompatPanel.setVisible(false);
                mtNoExistLabel.setVisible(true);
            }

            fiUnchangedRadioButton.setEnabled(true);
            fiUnchangedRadioButton.setSelected(true);
            fiShuffleRadioButton.setEnabled(true);
            fiRandomRadioButton.setEnabled(true);
            fiRandomEvenDistributionRadioButton.setEnabled(true);

            shopItemsPanel.setVisible(romHandler.hasShopRandomization());
            shUnchangedRadioButton.setEnabled(true);
            shUnchangedRadioButton.setSelected(true);
            shShuffleRadioButton.setEnabled(true);
            shRandomRadioButton.setEnabled(true);

            pickupItemsPanel.setVisible(romHandler.abilitiesPerPokemon() > 0);
            puUnchangedRadioButton.setEnabled(true);
            puUnchangedRadioButton.setSelected(true);
            puRandomRadioButton.setEnabled(true);

            int mtsAvailable = romHandler.miscTweaksAvailable();
            int mtCount = MiscTweak.allTweaks.size();
            List<JCheckBox> usableCheckBoxes = new ArrayList<>();

            for (int mti = 0; mti < mtCount; mti++) {
                MiscTweak mt = MiscTweak.allTweaks.get(mti);
                JCheckBox mtCB = tweakCheckBoxes.get(mti);
                mtCB.setSelected(false);
                if ((mtsAvailable & mt.getValue()) != 0) {
                    mtCB.setVisible(true);
                    mtCB.setEnabled(true);
                    usableCheckBoxes.add(mtCB);
                } else {
                    mtCB.setVisible(false);
                    mtCB.setEnabled(false);
                }
            }

            if (usableCheckBoxes.size() > 0) {
                setTweaksPanel(usableCheckBoxes);
                //tabbedPane1.setComponentAt(7,makeTweaksLayout(usableCheckBoxes));
                //miscTweaksPanel.setLayout(makeTweaksLayout(usableCheckBoxes));
            } else {
                mtNoneAvailableLabel.setVisible(true);
                liveTweaksPanel.setVisible(false);
                miscTweaksPanel.setVisible(true);
                //miscTweaksPanel.setLayout(noTweaksLayout);
            }

            if (romHandler.generationOfPokemon() < 6) {
                applyGameUpdateMenuItem.setVisible(false);
            } else {
                applyGameUpdateMenuItem.setVisible(true);
            }

            if (romHandler.hasGameUpdateLoaded()) {
                removeGameUpdateMenuItem.setVisible(true);
            } else {
                removeGameUpdateMenuItem.setVisible(false);
            }

            gameMascotLabel.setIcon(makeMascotIcon());

            if (romHandler instanceof AbstractDSRomHandler) {
                ((AbstractDSRomHandler) romHandler).closeInnerRom();
            } else if (romHandler instanceof Abstract3DSRomHandler) {
                ((Abstract3DSRomHandler) romHandler).closeInnerRom();
            }
        } catch (Exception e) {
            attemptToLogException(e, "GUI.processFailed","GUI.processFailedNoLog", null, null);
            romHandler = null;
            initialState();
        }
    }

    private void setRomNameLabel() {
        if (romHandler.hasGameUpdateLoaded()) {
            romNameLabel.setText(romHandler.getROMName() + " (" + romHandler.getGameUpdateVersion() + ")");
        } else {
            romNameLabel.setText(romHandler.getROMName());
        }
    }

    private void setTweaksPanel(List<JCheckBox> usableCheckBoxes) {
        mtNoneAvailableLabel.setVisible(false);
        miscTweaksPanel.setVisible(false);
        baseTweaksPanel.remove(liveTweaksPanel);
        makeTweaksLayout(usableCheckBoxes);
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.BOTH;
        c.weightx = 0.1;
        c.weighty = 0.1;
        c.gridx = 1;
        c.gridy = 1;
        baseTweaksPanel.add(liveTweaksPanel,c);
        liveTweaksPanel.setVisible(true);
    }

    private void enableOrDisableSubControls() {

        if (limitPokemonCheckBox.isSelected()) {
            limitPokemonButton.setEnabled(true);
        } else {
            limitPokemonButton.setEnabled(false);
        }

        boolean introCustomActive = genIntroPanel.isVisible() && genIntroModComboBox.isEnabled()
                && getSelectedOptionValue(genIntroModComboBox) == Settings.IntroPokemonMod.CUSTOM.ordinal();
        genIntroCustomComboBox.setEnabled(introCustomActive);

        boolean followEvolutionControlsEnabled = !peRandomEveryLevelRadioButton.isSelected();
        boolean followMegaEvolutionControlsEnabled = !(peRandomEveryLevelRadioButton.isSelected() && !noIrregularAltFormesCheckBox.isSelected() && peAllowAltFormesCheckBox.isSelected());

        if (peRandomEveryLevelRadioButton.isSelected()) {
            // If Evolve Every Level is enabled, unselect all "Follow Evolutions" controls
            pbsFollowEvolutionsCheckBox.setSelected(false);
            ptRandomFollowEvolutionsRadioButton.setEnabled(false);
            if (ptRandomFollowEvolutionsRadioButton.isSelected()) {
                ptRandomFollowEvolutionsRadioButton.setSelected(false);
                ptRandomCompletelyRadioButton.setSelected(true);
            }
            spRandomTwoEvosRadioButton.setEnabled(false);
            if (spRandomTwoEvosRadioButton.isSelected()) {
                spRandomTwoEvosRadioButton.setSelected(false);
                spRandomCompletelyRadioButton.setSelected(true);
            }
            paFollowEvolutionsCheckBox.setSelected(false);
            tmFollowEvolutionsCheckBox.setSelected(false);
            mtFollowEvolutionsCheckBox.setSelected(false);

            // If the Follow Mega Evolution controls should be disabled, deselect them here too
            if (!followMegaEvolutionControlsEnabled) {
                pbsFollowMegaEvosCheckBox.setSelected(false);
                ptFollowMegaEvosCheckBox.setSelected(false);
                paFollowMegaEvosCheckBox.setSelected(false);
            }

            // Also disable/unselect all the settings that make evolutions easier/possible,
            // since they aren't relevant in this scenario at all.
            peChangeImpossibleEvosCheckBox.setEnabled(false);
            peChangeImpossibleEvosCheckBox.setSelected(false);
            peMakeEvolutionsEasierCheckBox.setEnabled(false);
            peMakeEvolutionsEasierCheckBox.setSelected(false);
            peRemoveTimeBasedEvolutionsCheckBox.setEnabled(false);
            peRemoveTimeBasedEvolutionsCheckBox.setSelected(false);

            // Disable "Force Fully Evolved" Trainer Pokemon
            tpForceFullyEvolvedAtCheckBox.setSelected(false);
            tpForceFullyEvolvedAtCheckBox.setEnabled(false);
            tpForceFullyEvolvedAtSlider.setEnabled(false);
            tpForceFullyEvolvedAtSlider.setValue(tpForceFullyEvolvedAtSlider.getMinimum());
        } else {
            // All other "Follow Evolutions" controls get properly set/unset below
            // except this one, so manually enable it again.
            ptRandomFollowEvolutionsRadioButton.setEnabled(true);
            spRandomTwoEvosRadioButton.setEnabled(true);

            // The controls that make evolutions easier/possible, however,
            // need to all be manually re-enabled.
            peChangeImpossibleEvosCheckBox.setEnabled(true);
            peMakeEvolutionsEasierCheckBox.setEnabled(true);
            peRemoveTimeBasedEvolutionsCheckBox.setEnabled(true);

            // Re-enable "Force Fully Evolved" Trainer Pokemon
            tpForceFullyEvolvedAtCheckBox.setEnabled(true);
        }

        if (pbsUnchangedRadioButton.isSelected()) {
            pbsFollowEvolutionsCheckBox.setEnabled(false);
            pbsFollowEvolutionsCheckBox.setSelected(false);
            pbsFollowMegaEvosCheckBox.setEnabled(false);
            pbsFollowMegaEvosCheckBox.setSelected(false);
        } else {
            pbsFollowEvolutionsCheckBox.setEnabled(followEvolutionControlsEnabled);
            pbsFollowMegaEvosCheckBox.setEnabled(followMegaEvolutionControlsEnabled);
        }

        if (pbsRandomRadioButton.isSelected()) {
            if (pbsFollowEvolutionsCheckBox.isSelected() || pbsFollowMegaEvosCheckBox.isSelected()) {
                pbsAssignEvoStatsRandomlyCheckBox.setEnabled(true);
            } else {
                pbsAssignEvoStatsRandomlyCheckBox.setEnabled(false);
                pbsAssignEvoStatsRandomlyCheckBox.setSelected(false);
            }
        } else {
            pbsAssignEvoStatsRandomlyCheckBox.setEnabled(false);
            pbsAssignEvoStatsRandomlyCheckBox.setSelected(false);
        }

        if (pbsStandardizeEXPCurvesCheckBox.isSelected()) {
            pbsLegendariesSlowRadioButton.setEnabled(true);
            pbsStrongLegendariesSlowRadioButton.setEnabled(true);
            pbsAllMediumFastRadioButton.setEnabled(true);
            pbsEXPCurveComboBox.setEnabled(true);
        } else {
            pbsLegendariesSlowRadioButton.setEnabled(false);
            pbsLegendariesSlowRadioButton.setSelected(true);
            pbsStrongLegendariesSlowRadioButton.setEnabled(false);
            pbsAllMediumFastRadioButton.setEnabled(false);
            pbsEXPCurveComboBox.setEnabled(false);
        }

        if (pbsUpdateBaseStatsCheckBox.isSelected()) {
            pbsUpdateComboBox.setEnabled(true);
        } else {
            pbsUpdateComboBox.setEnabled(false);
        }

        if (ptUnchangedRadioButton.isSelected()) {
            ptFollowMegaEvosCheckBox.setEnabled(false);
            ptFollowMegaEvosCheckBox.setSelected(false);
            ptIsDualTypeCheckBox.setEnabled(false);
            ptIsDualTypeCheckBox.setSelected(false);
        } else {
            ptFollowMegaEvosCheckBox.setEnabled(followMegaEvolutionControlsEnabled);
            ptIsDualTypeCheckBox.setEnabled(true);
        }

        if (paRandomRadioButton.isSelected()) {
            paAllowWonderGuardCheckBox.setEnabled(true);
            paFollowEvolutionsCheckBox.setEnabled(followEvolutionControlsEnabled);
            paFollowMegaEvosCheckBox.setEnabled(followMegaEvolutionControlsEnabled);
            paTrappingAbilitiesCheckBox.setEnabled(true);
            paNegativeAbilitiesCheckBox.setEnabled(true);
            paBadAbilitiesCheckBox.setEnabled(true);
            paWeighDuplicatesTogetherCheckBox.setEnabled(true);
            paEnsureTwoAbilitiesCheckbox.setEnabled(true);
        } else {
            paAllowWonderGuardCheckBox.setEnabled(false);
            paAllowWonderGuardCheckBox.setSelected(false);
            paFollowEvolutionsCheckBox.setEnabled(false);
            paFollowEvolutionsCheckBox.setSelected(false);
            paTrappingAbilitiesCheckBox.setEnabled(false);
            paTrappingAbilitiesCheckBox.setSelected(false);
            paNegativeAbilitiesCheckBox.setEnabled(false);
            paNegativeAbilitiesCheckBox.setSelected(false);
            paBadAbilitiesCheckBox.setEnabled(false);
            paBadAbilitiesCheckBox.setSelected(false);
            paFollowMegaEvosCheckBox.setEnabled(false);
            paFollowMegaEvosCheckBox.setSelected(false);
            paWeighDuplicatesTogetherCheckBox.setEnabled(false);
            paWeighDuplicatesTogetherCheckBox.setSelected(false);
            paEnsureTwoAbilitiesCheckbox.setEnabled(false);
            paEnsureTwoAbilitiesCheckbox.setSelected(false);
        }

        if (peRandomRadioButton.isSelected()) {
            peSimilarStrengthCheckBox.setEnabled(true);
            peSameTypingCheckBox.setEnabled(true);
            peLimitEvolutionsToThreeCheckBox.setEnabled(true);
            peForceChangeCheckBox.setEnabled(true);
            peAllowAltFormesCheckBox.setEnabled(true);
        } else if (peRandomEveryLevelRadioButton.isSelected()) {
            peSimilarStrengthCheckBox.setEnabled(false);
            peSimilarStrengthCheckBox.setSelected(false);
            peSameTypingCheckBox.setEnabled(true);
            peLimitEvolutionsToThreeCheckBox.setEnabled(false);
            peLimitEvolutionsToThreeCheckBox.setSelected(false);
            peForceChangeCheckBox.setEnabled(true);
            peAllowAltFormesCheckBox.setEnabled(true);
        } else {
            peSimilarStrengthCheckBox.setEnabled(false);
            peSimilarStrengthCheckBox.setSelected(false);
            peSameTypingCheckBox.setEnabled(false);
            peSameTypingCheckBox.setSelected(false);
            peLimitEvolutionsToThreeCheckBox.setEnabled(false);
            peLimitEvolutionsToThreeCheckBox.setSelected(false);
            peForceChangeCheckBox.setEnabled(false);
            peForceChangeCheckBox.setSelected(false);
            peAllowAltFormesCheckBox.setEnabled(false);
            peAllowAltFormesCheckBox.setSelected(false);
        }

        boolean spCustomStatus = spCustomRadioButton.isSelected();
        boolean spRandomAllStatus = spRandomCompletelyRadioButton.isSelected();
        spComboBox1.setEnabled(spCustomStatus);
        spComboBox2.setEnabled(spCustomStatus);
        spComboBox3.setEnabled(spCustomStatus);
        spCustomSetAllRandomButton.setEnabled(spCustomRadioButton.isEnabled());
        spSameTypeComboBox.setEnabled(spSameTypeBaseRadioButton.isSelected() && spSameTypeBaseRadioButton.isEnabled());
        JComboBox<?>[] spSlotBoxes = new JComboBox<?>[] { spComboBox1, spComboBox2, spComboBox3 };
        for (int i = 0; i < 3; i++) {
            boolean slotFilterActive = spSlotBoxes[i].isVisible()
                    && ((spCustomStatus && spSlotBoxes[i].getSelectedIndex() == 0) || spRandomAllStatus);
            spFilterSlotLabels[i].setEnabled(slotFilterActive);
            spFilterTypeCombos[i].setEnabled(slotFilterActive);
            spFilterGenCombos[i].setEnabled(slotFilterActive);
            spFilterEvoCombos[i].setEnabled(slotFilterActive);
        }

        if (spUnchangedRadioButton.isSelected()) {
            spAllowAltFormesCheckBox.setEnabled(false);
            spAllowAltFormesCheckBox.setSelected(false);
        } else {
            spAllowAltFormesCheckBox.setEnabled(true);
        }

        if (spRandomizeStarterHeldItemsCheckBox.isSelected()) {
            spBanBadItemsCheckBox.setEnabled(true);
        } else {
            spBanBadItemsCheckBox.setEnabled(false);
            spBanBadItemsCheckBox.setSelected(false);
        }

        if (stpUnchangedRadioButton.isSelected()) {
            stpRandomize600BSTCheckBox.setEnabled(false);
            stpRandomize600BSTCheckBox.setSelected(false);
            stpAllowAltFormesCheckBox.setEnabled(false);
            stpAllowAltFormesCheckBox.setSelected(false);
            stpSwapMegaEvosCheckBox.setEnabled(false);
            stpSwapMegaEvosCheckBox.setSelected(false);
            stpFixMusicCheckBox.setEnabled(false);
            stpFixMusicCheckBox.setSelected(false);
        } else {
            stpRandomize600BSTCheckBox.setEnabled(true);
            stpAllowAltFormesCheckBox.setEnabled(true);
            stpSwapMegaEvosCheckBox.setEnabled(true);
            stpFixMusicCheckBox.setEnabled(true);
        }

        if (stpRandomSimilarStrengthRadioButton.isSelected()) {
            stpLimitMainGameLegendariesCheckBox.setEnabled(stpLimitMainGameLegendariesCheckBox.isVisible());
        } else {
            stpLimitMainGameLegendariesCheckBox.setEnabled(false);
            stpLimitMainGameLegendariesCheckBox.setSelected(false);
        }

        if (stpPercentageLevelModifierCheckBox.isSelected()) {
            stpPercentageLevelModifierSlider.setEnabled(true);
        } else {
            stpPercentageLevelModifierSlider.setEnabled(false);
            stpPercentageLevelModifierSlider.setValue(0);
        }

        if (igtUnchangedRadioButton.isSelected()) {
            igtRandomizeItemsCheckBox.setEnabled(false);
            igtRandomizeItemsCheckBox.setSelected(false);
            igtRandomizeIVsCheckBox.setEnabled(false);
            igtRandomizeIVsCheckBox.setSelected(false);
            igtRandomizeNicknamesCheckBox.setEnabled(false);
            igtRandomizeNicknamesCheckBox.setSelected(false);
            igtRandomizeOTsCheckBox.setEnabled(false);
            igtRandomizeOTsCheckBox.setSelected(false);
        } else {
            igtRandomizeItemsCheckBox.setEnabled(true);
            igtRandomizeIVsCheckBox.setEnabled(true);
            igtRandomizeNicknamesCheckBox.setEnabled(true);
            igtRandomizeOTsCheckBox.setEnabled(true);
        }

        if (mdUpdateMovesCheckBox.isSelected()) {
            mdUpdateComboBox.setEnabled(true);
        } else {
            mdUpdateComboBox.setEnabled(false);
        }

        if (pmsMetronomeOnlyModeRadioButton.isSelected() || pmsUnchangedRadioButton.isSelected()) {
            pmsGuaranteedLevel1MovesCheckBox.setEnabled(false);
            pmsGuaranteedLevel1MovesCheckBox.setSelected(false);
            pmsForceGoodDamagingCheckBox.setEnabled(false);
            pmsForceGoodDamagingCheckBox.setSelected(false);
            pmsReorderDamagingMovesCheckBox.setEnabled(false);
            pmsReorderDamagingMovesCheckBox.setSelected(false);
            pmsNoGameBreakingMovesCheckBox.setEnabled(false);
            pmsNoGameBreakingMovesCheckBox.setSelected(false);
            pmsEvolutionMovesCheckBox.setEnabled(false);
            pmsEvolutionMovesCheckBox.setSelected(false);
        } else {
            pmsGuaranteedLevel1MovesCheckBox.setEnabled(true);
            pmsForceGoodDamagingCheckBox.setEnabled(true);
            pmsReorderDamagingMovesCheckBox.setEnabled(true);
            pmsNoGameBreakingMovesCheckBox.setEnabled(true);
            pmsEvolutionMovesCheckBox.setEnabled(true);
        }

        if (pmsMetronomeOnlyModeRadioButton.isSelected()) {
            pmsEarlyGameMoveSafetyCheckBox.setEnabled(false);
            pmsEarlyGameMoveSafetyCheckBox.setSelected(false);
        } else {
            pmsEarlyGameMoveSafetyCheckBox.setEnabled(true);
        }

        if (pmsGuaranteedLevel1MovesCheckBox.isSelected()) {
            pmsGuaranteedLevel1MovesSlider.setEnabled(true);
        } else {
            pmsGuaranteedLevel1MovesSlider.setEnabled(false);
            pmsGuaranteedLevel1MovesSlider.setValue(pmsGuaranteedLevel1MovesSlider.getMinimum());
        }

        if (pmsForceGoodDamagingCheckBox.isSelected()) {
            pmsForceGoodDamagingSlider.setEnabled(true);
        } else {
            pmsForceGoodDamagingSlider.setEnabled(false);
            pmsForceGoodDamagingSlider.setValue(pmsForceGoodDamagingSlider.getMinimum());
        }

        if (isTrainerSetting(TRAINER_UNCHANGED)) {
            tpSimilarStrengthCheckBox.setEnabled(false);
            tpSimilarStrengthCheckBox.setSelected(false);
            tpDontUseLegendariesCheckBox.setEnabled(false);
            tpDontUseLegendariesCheckBox.setSelected(false);
            tpNoEarlyWonderGuardCheckBox.setEnabled(false);
            tpNoEarlyWonderGuardCheckBox.setSelected(false);
            tpAllowAlternateFormesCheckBox.setEnabled(false);
            tpAllowAlternateFormesCheckBox.setSelected(false);
            tpSwapMegaEvosCheckBox.setEnabled(false);
            tpSwapMegaEvosCheckBox.setSelected(false);
            tpRandomShinyTrainerPokemonCheckBox.setEnabled(false);
            tpRandomShinyTrainerPokemonCheckBox.setSelected(false);
            tpDoubleBattleModeCheckBox.setEnabled(false);
            tpDoubleBattleModeCheckBox.setSelected(false);
            tpBossTrainersCheckBox.setEnabled(false);
            tpBossTrainersCheckBox.setSelected(false);
            tpImportantTrainersCheckBox.setEnabled(false);
            tpImportantTrainersCheckBox.setSelected(false);
            tpRegularTrainersCheckBox.setEnabled(false);
            tpRegularTrainersCheckBox.setSelected(false);
            tpBossTrainersItemsCheckBox.setEnabled(false);
            tpBossTrainersItemsCheckBox.setSelected(false);
            tpImportantTrainersItemsCheckBox.setEnabled(false);
            tpImportantTrainersItemsCheckBox.setSelected(false);
            tpRegularTrainersItemsCheckBox.setEnabled(false);
            tpRegularTrainersItemsCheckBox.setSelected(false);
            tpConsumableItemsOnlyCheckBox.setEnabled(false);
            tpConsumableItemsOnlyCheckBox.setSelected(false);
            tpSensibleItemsCheckBox.setEnabled(false);
            tpSensibleItemsCheckBox.setSelected(false);
            tpHighestLevelGetsItemCheckBox.setEnabled(false);
            tpHighestLevelGetsItemCheckBox.setSelected(false);
            tpEliteFourUniquePokemonCheckBox.setEnabled(false);
            tpEliteFourUniquePokemonCheckBox.setSelected(false);
            tpKeepLegendariesSeparateCheckBox.setEnabled(false);
            tpKeepLegendariesSeparateCheckBox.setSelected(false);
            tpEvoStageLabel.setEnabled(false);
            tpEvoStageComboBox.setEnabled(false);
            tpEvoStageComboBox.setSelectedIndex(0);
        } else {
            tpSimilarStrengthCheckBox.setEnabled(true);
            tpDontUseLegendariesCheckBox.setEnabled(true);
            tpNoEarlyWonderGuardCheckBox.setEnabled(true);
            tpAllowAlternateFormesCheckBox.setEnabled(true);
            if (currentRestrictions == null || currentRestrictions.allowTrainerSwapMegaEvolvables(
                    romHandler.forceSwapStaticMegaEvos(), isTrainerSetting(TRAINER_TYPE_THEMED))) {
                tpSwapMegaEvosCheckBox.setEnabled(true);
            } else {
                tpSwapMegaEvosCheckBox.setEnabled(false);
                tpSwapMegaEvosCheckBox.setSelected(false);
            }
            tpRandomShinyTrainerPokemonCheckBox.setEnabled(true);
            tpDoubleBattleModeCheckBox.setEnabled(tpDoubleBattleModeCheckBox.isVisible());
            tpBossTrainersCheckBox.setEnabled(tpBossTrainersCheckBox.isVisible());
            tpImportantTrainersCheckBox.setEnabled(tpImportantTrainersCheckBox.isVisible());
            tpRegularTrainersCheckBox.setEnabled(tpRegularTrainersCheckBox.isVisible());
            tpBossTrainersItemsCheckBox.setEnabled(tpBossTrainersItemsCheckBox.isVisible());
            tpImportantTrainersItemsCheckBox.setEnabled(tpImportantTrainersItemsCheckBox.isVisible());
            tpRegularTrainersItemsCheckBox.setEnabled(tpRegularTrainersItemsCheckBox.isVisible());
            tpEliteFourUniquePokemonCheckBox.setEnabled(tpEliteFourUniquePokemonCheckBox.isVisible());
            tpKeepLegendariesSeparateCheckBox.setEnabled(true);
            tpEvoStageLabel.setEnabled(true);
            tpEvoStageComboBox.setEnabled(true);
        }

        if (tpForceFullyEvolvedAtCheckBox.isSelected()) {
            tpForceFullyEvolvedAtSlider.setEnabled(true);
        } else {
            tpForceFullyEvolvedAtSlider.setEnabled(false);
            tpForceFullyEvolvedAtSlider.setValue(tpForceFullyEvolvedAtSlider.getMinimum());
        }

        if (tpPercentageLevelModifierCheckBox.isSelected()) {
            tpPercentageLevelModifierSlider.setEnabled(true);
        } else {
            tpPercentageLevelModifierSlider.setEnabled(false);
            tpPercentageLevelModifierSlider.setValue(0);
        }

        if (tpBossTrainersCheckBox.isSelected()) {
            tpBossTrainersSpinner.setEnabled(true);
        } else {
            tpBossTrainersSpinner.setEnabled(false);
            tpBossTrainersSpinner.setValue(1);
        }

        if (tpImportantTrainersCheckBox.isSelected()) {
            tpImportantTrainersSpinner.setEnabled(true);
        } else {
            tpImportantTrainersSpinner.setEnabled(false);
            tpImportantTrainersSpinner.setValue(1);
        }

        if (tpRegularTrainersCheckBox.isSelected()) {
            tpRegularTrainersSpinner.setEnabled(true);
        } else {
            tpRegularTrainersSpinner.setEnabled(false);
            tpRegularTrainersSpinner.setValue(1);
        }

        if (tpBossTrainersItemsCheckBox.isSelected() || tpImportantTrainersItemsCheckBox.isSelected() ||
                tpRegularTrainersItemsCheckBox.isSelected()) {
            tpConsumableItemsOnlyCheckBox.setEnabled(true);
            tpSensibleItemsCheckBox.setEnabled(true);
            tpHighestLevelGetsItemCheckBox.setEnabled(true);
        } else {
            tpConsumableItemsOnlyCheckBox.setEnabled(false);
            tpSensibleItemsCheckBox.setEnabled(false);
            tpHighestLevelGetsItemCheckBox.setEnabled(false);
        }

        if (!peRandomEveryLevelRadioButton.isSelected() && (!spUnchangedRadioButton.isSelected() || !isTrainerSetting(TRAINER_UNCHANGED))) {
            tpRivalCarriesStarterCheckBox.setEnabled(true);
        } else {
            tpRivalCarriesStarterCheckBox.setEnabled(false);
            tpRivalCarriesStarterCheckBox.setSelected(false);
        }

        if (isTrainerSetting(TRAINER_TYPE_THEMED)) {
            tpWeightTypesCheckBox.setEnabled(true);
        } else {
            tpWeightTypesCheckBox.setEnabled(false);
            tpWeightTypesCheckBox.setSelected(false);
        }

        if (tpEliteFourUniquePokemonCheckBox.isSelected()) {
            tpEliteFourUniquePokemonSpinner.setEnabled(true);
        } else {
            tpEliteFourUniquePokemonSpinner.setEnabled(false);
            tpEliteFourUniquePokemonSpinner.setValue(1);
        }

        if (!totpUnchangedRadioButton.isSelected() || !totpAllyUnchangedRadioButton.isSelected()) {
            totpAllowAltFormesCheckBox.setEnabled(true);
            totpKeepLegendariesSeparateCheckBox.setEnabled(true);
            totpEvoStageLabel.setEnabled(true);
            totpEvoStageComboBox.setEnabled(true);
        } else {
            totpAllowAltFormesCheckBox.setEnabled(false);
            totpAllowAltFormesCheckBox.setSelected(false);
            totpKeepLegendariesSeparateCheckBox.setEnabled(false);
            totpKeepLegendariesSeparateCheckBox.setSelected(false);
            totpEvoStageLabel.setEnabled(false);
            totpEvoStageComboBox.setEnabled(false);
            totpEvoStageComboBox.setSelectedIndex(0);
        }

        if (totpPercentageLevelModifierCheckBox.isSelected()) {
            totpPercentageLevelModifierSlider.setEnabled(true);
        } else {
            totpPercentageLevelModifierSlider.setEnabled(false);
            totpPercentageLevelModifierSlider.setValue(0);
        }

        if (wpRandomRadioButton.isSelected()) {
            wpARNoneRadioButton.setEnabled(true);
            wpARSimilarStrengthRadioButton.setEnabled(true);
            wpARCatchEmAllModeRadioButton.setEnabled(true);
            wpARTypeThemeAreasRadioButton.setEnabled(true);
            wpBalanceShakingGrassPokemonCheckBox.setEnabled(true);
        } else if (wpArea1To1RadioButton.isSelected()) {
            wpARNoneRadioButton.setEnabled(true);
            wpARSimilarStrengthRadioButton.setEnabled(true);
            wpARCatchEmAllModeRadioButton.setEnabled(true);
            wpARTypeThemeAreasRadioButton.setEnabled(true);
            wpBalanceShakingGrassPokemonCheckBox.setEnabled(false);
        } else if (wpGlobal1To1RadioButton.isSelected()) {
            if (wpARCatchEmAllModeRadioButton.isSelected() || wpARTypeThemeAreasRadioButton.isSelected()) {
                wpARNoneRadioButton.setSelected(true);
            }
            wpARNoneRadioButton.setEnabled(true);
            wpARSimilarStrengthRadioButton.setEnabled(true);
            wpARCatchEmAllModeRadioButton.setEnabled(false);
            wpARTypeThemeAreasRadioButton.setEnabled(false);
            wpBalanceShakingGrassPokemonCheckBox.setEnabled(false);
        } else {
            wpARNoneRadioButton.setEnabled(false);
            wpARNoneRadioButton.setSelected(true);
            wpARSimilarStrengthRadioButton.setEnabled(false);
            wpARCatchEmAllModeRadioButton.setEnabled(false);
            wpARTypeThemeAreasRadioButton.setEnabled(false);
            wpBalanceShakingGrassPokemonCheckBox.setEnabled(false);
        }

        if (wpUnchangedRadioButton.isSelected()) {
            wpUseTimeBasedEncountersCheckBox.setEnabled(false);
            wpUseTimeBasedEncountersCheckBox.setSelected(false);
            wpDontUseLegendariesCheckBox.setEnabled(false);
            wpDontUseLegendariesCheckBox.setSelected(false);
            wpAllowAltFormesCheckBox.setEnabled(false);
            wpAllowAltFormesCheckBox.setSelected(false);
            wpKeepLegendariesSeparateCheckBox.setEnabled(false);
            wpKeepLegendariesSeparateCheckBox.setSelected(false);
            wpEvoStageLabel.setEnabled(false);
            wpEvoStageComboBox.setEnabled(false);
            wpEvoStageComboBox.setSelectedIndex(0);
        } else {
            wpUseTimeBasedEncountersCheckBox.setEnabled(true);
            wpDontUseLegendariesCheckBox.setEnabled(true);
            wpAllowAltFormesCheckBox.setEnabled(true);
            wpKeepLegendariesSeparateCheckBox.setEnabled(true);
            wpEvoStageLabel.setEnabled(true);
            wpEvoStageComboBox.setEnabled(true);
        }

        if (wpRandomizeHeldItemsCheckBox.isSelected()
                && wpRandomizeHeldItemsCheckBox.isVisible()
                && wpRandomizeHeldItemsCheckBox.isEnabled()) { // ??? why all three
            wpBanBadItemsCheckBox.setEnabled(true);
        } else {
            wpBanBadItemsCheckBox.setEnabled(false);
            wpBanBadItemsCheckBox.setSelected(false);
        }

        if (wpSetMinimumCatchRateCheckBox.isSelected()) {
            wpSetMinimumCatchRateSlider.setEnabled(true);
        } else {
            wpSetMinimumCatchRateSlider.setEnabled(false);
            wpSetMinimumCatchRateSlider.setValue(0);
        }

        if (wpPercentageLevelModifierCheckBox.isSelected()) {
            wpPercentageLevelModifierSlider.setEnabled(true);
        } else {
            wpPercentageLevelModifierSlider.setEnabled(false);
            wpPercentageLevelModifierSlider.setValue(0);
        }

        if (pmsMetronomeOnlyModeRadioButton.isSelected()) {
            tmUnchangedRadioButton.setEnabled(false);
            tmRandomRadioButton.setEnabled(false);
            tmUnchangedRadioButton.setSelected(true);

            mtUnchangedRadioButton.setEnabled(false);
            mtRandomRadioButton.setEnabled(false);
            mtUnchangedRadioButton.setSelected(true);

            tmLevelupMoveSanityCheckBox.setEnabled(false);
            tmLevelupMoveSanityCheckBox.setSelected(false);
            tmKeepFieldMoveTMsCheckBox.setEnabled(false);
            tmKeepFieldMoveTMsCheckBox.setSelected(false);
            tmForceGoodDamagingCheckBox.setEnabled(false);
            tmForceGoodDamagingCheckBox.setSelected(false);
            tmNoGameBreakingMovesCheckBox.setEnabled(false);
            tmNoGameBreakingMovesCheckBox.setSelected(false);
            tmFollowEvolutionsCheckBox.setEnabled(false);
            tmFollowEvolutionsCheckBox.setSelected(false);

            mtLevelupMoveSanityCheckBox.setEnabled(false);
            mtLevelupMoveSanityCheckBox.setSelected(false);
            mtKeepFieldMoveTutorsCheckBox.setEnabled(false);
            mtKeepFieldMoveTutorsCheckBox.setSelected(false);
            mtForceGoodDamagingCheckBox.setEnabled(false);
            mtForceGoodDamagingCheckBox.setSelected(false);
            mtNoGameBreakingMovesCheckBox.setEnabled(false);
            mtNoGameBreakingMovesCheckBox.setSelected(false);
            mtFollowEvolutionsCheckBox.setEnabled(false);
            mtFollowEvolutionsCheckBox.setSelected(false);
        } else {
            tmUnchangedRadioButton.setEnabled(true);
            tmRandomRadioButton.setEnabled(true);

            mtUnchangedRadioButton.setEnabled(true);
            mtRandomRadioButton.setEnabled(true);

            if (!(pmsUnchangedRadioButton.isSelected()) || !(tmUnchangedRadioButton.isSelected())
                    || !(thcUnchangedRadioButton.isSelected())) {
                tmLevelupMoveSanityCheckBox.setEnabled(true);
            } else {
                tmLevelupMoveSanityCheckBox.setEnabled(false);
                tmLevelupMoveSanityCheckBox.setSelected(false);
            }

            if ((!thcUnchangedRadioButton.isSelected()) || (tmLevelupMoveSanityCheckBox.isSelected())) {
                tmFollowEvolutionsCheckBox.setEnabled(followEvolutionControlsEnabled);
            }
            else {
                tmFollowEvolutionsCheckBox.setEnabled(false);
                tmFollowEvolutionsCheckBox.setSelected(false);
            }

            if (!(tmUnchangedRadioButton.isSelected())) {
                tmKeepFieldMoveTMsCheckBox.setEnabled(true);
                tmForceGoodDamagingCheckBox.setEnabled(true);
                tmNoGameBreakingMovesCheckBox.setEnabled(true);
            } else {
                tmKeepFieldMoveTMsCheckBox.setEnabled(false);
                tmKeepFieldMoveTMsCheckBox.setSelected(false);
                tmForceGoodDamagingCheckBox.setEnabled(false);
                tmForceGoodDamagingCheckBox.setSelected(false);
                tmNoGameBreakingMovesCheckBox.setEnabled(false);
                tmNoGameBreakingMovesCheckBox.setSelected(false);
            }

            if (romHandler.hasMoveTutors()
                    && (!(pmsUnchangedRadioButton.isSelected()) || !(mtUnchangedRadioButton.isSelected())
                    || !(mtcUnchangedRadioButton.isSelected()))) {
                mtLevelupMoveSanityCheckBox.setEnabled(true);
            } else {
                mtLevelupMoveSanityCheckBox.setEnabled(false);
                mtLevelupMoveSanityCheckBox.setSelected(false);
            }

            if (!(mtcUnchangedRadioButton.isSelected()) || (mtLevelupMoveSanityCheckBox.isSelected())) {
                mtFollowEvolutionsCheckBox.setEnabled(followEvolutionControlsEnabled);
            }
            else {
                mtFollowEvolutionsCheckBox.setEnabled(false);
                mtFollowEvolutionsCheckBox.setSelected(false);
            }

            if (romHandler.hasMoveTutors() && !(mtUnchangedRadioButton.isSelected())) {
                mtKeepFieldMoveTutorsCheckBox.setEnabled(true);
                mtForceGoodDamagingCheckBox.setEnabled(true);
                mtNoGameBreakingMovesCheckBox.setEnabled(true);
            } else {
                mtKeepFieldMoveTutorsCheckBox.setEnabled(false);
                mtKeepFieldMoveTutorsCheckBox.setSelected(false);
                mtForceGoodDamagingCheckBox.setEnabled(false);
                mtForceGoodDamagingCheckBox.setSelected(false);
                mtNoGameBreakingMovesCheckBox.setEnabled(false);
                mtNoGameBreakingMovesCheckBox.setSelected(false);
            }
        }

        if (tmForceGoodDamagingCheckBox.isSelected()) {
            tmForceGoodDamagingSlider.setEnabled(true);
        } else {
            tmForceGoodDamagingSlider.setEnabled(false);
            tmForceGoodDamagingSlider.setValue(tmForceGoodDamagingSlider.getMinimum());
        }

        if (mtForceGoodDamagingCheckBox.isSelected()) {
            mtForceGoodDamagingSlider.setEnabled(true);
        } else {
            mtForceGoodDamagingSlider.setEnabled(false);
            mtForceGoodDamagingSlider.setValue(mtForceGoodDamagingSlider.getMinimum());
        }

        tmFullHMCompatibilityCheckBox.setEnabled(!thcFullCompatibilityRadioButton.isSelected());

        if (fiRandomRadioButton.isSelected() && fiRandomRadioButton.isVisible() && fiRandomRadioButton.isEnabled()) {
            fiBanBadItemsCheckBox.setEnabled(true);
        } else if (fiRandomEvenDistributionRadioButton.isSelected() && fiRandomEvenDistributionRadioButton.isVisible()
                && fiRandomEvenDistributionRadioButton.isEnabled()) {
            fiBanBadItemsCheckBox.setEnabled(true);
        } else {
            fiBanBadItemsCheckBox.setEnabled(false);
            fiBanBadItemsCheckBox.setSelected(false);
        }

        if (shRandomRadioButton.isSelected() && shRandomRadioButton.isVisible() && shRandomRadioButton.isEnabled()) {
            shBanBadItemsCheckBox.setEnabled(true);
            shBanRegularShopItemsCheckBox.setEnabled(true);
            shBanOverpoweredShopItemsCheckBox.setEnabled(true);
            shBalanceShopItemPricesCheckBox.setEnabled(true);
            shGuaranteeEvolutionItemsCheckBox.setEnabled(true);
            shGuaranteeXItemsCheckBox.setEnabled(true);
            shGuaranteeTMItemsCheckBox.setEnabled(true);
        } else {
            shBanBadItemsCheckBox.setEnabled(false);
            shBanBadItemsCheckBox.setSelected(false);
            shBanRegularShopItemsCheckBox.setEnabled(false);
            shBanRegularShopItemsCheckBox.setSelected(false);
            shBanOverpoweredShopItemsCheckBox.setEnabled(false);
            shBanOverpoweredShopItemsCheckBox.setSelected(false);
            shBalanceShopItemPricesCheckBox.setEnabled(false);
            shBalanceShopItemPricesCheckBox.setSelected(false);
            shGuaranteeEvolutionItemsCheckBox.setEnabled(false);
            shGuaranteeEvolutionItemsCheckBox.setSelected(false);
            shGuaranteeXItemsCheckBox.setEnabled(false);
            shGuaranteeXItemsCheckBox.setSelected(false);
            shGuaranteeTMItemsCheckBox.setEnabled(false);
            shGuaranteeTMItemsCheckBox.setSelected(false);
        }

        if (puRandomRadioButton.isSelected() && puRandomRadioButton.isVisible() && puRandomRadioButton.isEnabled()) {
            puBanBadItemsCheckBox.setEnabled(true);
        } else {
            puBanBadItemsCheckBox.setEnabled(false);
            puBanBadItemsCheckBox.setSelected(false);
        }
    }

    private void initTweaksPanel() {
        tweakCheckBoxes = new ArrayList<>();
        int numTweaks = MiscTweak.allTweaks.size();
        for (int i = 0; i < numTweaks; i++) {
            MiscTweak ct = MiscTweak.allTweaks.get(i);
            JCheckBox tweakBox = new JCheckBox();
            tweakBox.setText(ct.getTweakName());
            tweakBox.setToolTipText(ct.getTooltipText());
            tweakCheckBoxes.add(tweakBox);
        }
    }

    private void makeTweaksLayout(List<JCheckBox> tweaks) {
        liveTweaksPanel = new JPanel(new GridBagLayout());
        TitledBorder border = BorderFactory.createTitledBorder("Misc. Tweaks");
        border.setTitleFont(border.getTitleFont().deriveFont(Font.BOLD));
        liveTweaksPanel.setBorder(border);

        int numTweaks = tweaks.size();
        Iterator<JCheckBox> tweaksIterator = tweaks.iterator();

        GridBagConstraints c = new GridBagConstraints();
        c.anchor = GridBagConstraints.FIRST_LINE_START;
        c.insets = new Insets(5,5,0,5);

        int TWEAK_COLS = 4;
        int numCols = Math.min(TWEAK_COLS, numTweaks);

        for (int row = 0; row <= numTweaks / numCols; row++) {
            for (int col = 0; col < numCols; col++) {
                if (!tweaksIterator.hasNext()) break;
                c.gridx = col;
                c.gridy = row;
                liveTweaksPanel.add(tweaksIterator.next(),c);
            }
        }

        // Pack the checkboxes together

        GridBagConstraints horizontalC = new GridBagConstraints();
        horizontalC.gridx = numCols;
        horizontalC.gridy = 0;
        horizontalC.weightx = 0.1;

        GridBagConstraints verticalC = new GridBagConstraints();
        verticalC.gridx = 0;
        verticalC.gridy = (numTweaks / numCols) + 1;
        verticalC.weighty = 0.1;

        liveTweaksPanel.add(new JSeparator(SwingConstants.HORIZONTAL),horizontalC);
        liveTweaksPanel.add(new JSeparator(SwingConstants.VERTICAL),verticalC);
    }

    private void populateDropdowns() {
        List<Pokemon> currentStarters = romHandler.getStarters();
        List<Pokemon> allPokes =
                romHandler.generationOfPokemon() >= 6 ?
                        romHandler.getPokemonInclFormes()
                                .stream()
                                .filter(pk -> pk == null || !pk.actuallyCosmetic)
                                .collect(Collectors.toList()) :
                        romHandler.getPokemon();
        String[] pokeNames = new String[allPokes.size()];
        pokeNames[0] = bundle.getString("GUI.spCustomSlotRandomOption");
        for (int i = 1; i < allPokes.size(); i++) {
            pokeNames[i] = allPokes.get(i).fullName();

        }

        spComboBox1.setModel(new DefaultComboBoxModel<>(pokeNames));
        spComboBox1.setSelectedIndex(allPokes.indexOf(currentStarters.get(0)));
        spComboBox2.setModel(new DefaultComboBoxModel<>(pokeNames));
        spComboBox2.setSelectedIndex(allPokes.indexOf(currentStarters.get(1)));
        if (!romHandler.isYellow()) {
            spComboBox3.setModel(new DefaultComboBoxModel<>(pokeNames));
            spComboBox3.setSelectedIndex(allPokes.indexOf(currentStarters.get(2)));
        }

        List<Type> inGameTypes = new ArrayList<>();
        for (Type t : Type.values()) {
            if (!t.isHackOnly && romHandler.typeInGame(t)) {
                inGameTypes.add(t);
            }
        }
        ComboOption[] sameTypeOptions = new ComboOption[1 + inGameTypes.size()];
        sameTypeOptions[0] = new ComboOption(0, bundle.getString("GUI.spSameType.random"));
        ComboOption[] slotTypeOptions = new ComboOption[1 + inGameTypes.size()];
        slotTypeOptions[0] = new ComboOption(0, bundle.getString("GUI.spFilterType.any"));
        for (int ti = 0; ti < inGameTypes.size(); ti++) {
            Type t = inGameTypes.get(ti);
            String tName = getLocalizedTypeName(t);
            sameTypeOptions[ti + 1] = new ComboOption(t.ordinal() + 1, tName);
            slotTypeOptions[ti + 1] = new ComboOption(t.ordinal() + 1, tName);
        }
        spSameTypeComboBox.setModel(new DefaultComboBoxModel<>(sameTypeOptions));
        spSameTypeComboBox.setSelectedIndex(0);

        int maxGen = romHandler.generationOfPokemon();
        ComboOption[] genOptions = new ComboOption[1 + maxGen];
        genOptions[0] = new ComboOption(0, bundle.getString("GUI.spFilterGen.any"));
        for (int g = 1; g <= maxGen; g++) {
            genOptions[g] = new ComboOption(g, String.format(bundle.getString("GUI.spFilterGen.item"), g));
        }
        for (int i = 0; i < 3; i++) {
            spFilterTypeCombos[i].setModel(new DefaultComboBoxModel<>(slotTypeOptions.clone()));
            spFilterTypeCombos[i].setSelectedIndex(0);
            spFilterGenCombos[i].setModel(new DefaultComboBoxModel<>(genOptions.clone()));
            spFilterGenCombos[i].setSelectedIndex(0);
            spFilterEvoCombos[i].setSelectedIndex(0);
        }

        List<Pokemon> basePokes = romHandler.getPokemon();
        String[] introNames = new String[basePokes.size()];
        introNames[0] = bundle.getString("GUI.genIntro.randomOption");
        for (int i = 1; i < basePokes.size(); i++) {
            Pokemon pk = basePokes.get(i);
            introNames[i] = pk != null ? pk.fullName() : ("#" + i);
        }
        genIntroCustomComboBox.setModel(new DefaultComboBoxModel<>(introNames));
        genIntroCustomComboBox.setSelectedIndex(0);

        String[] baseStatGenerationNumbers = new String[Math.min(4, GlobalConstants.HIGHEST_POKEMON_GEN - romHandler.generationOfPokemon())];
        int j = Math.max(6, romHandler.generationOfPokemon() + 1);
        for (int i = 0; i < baseStatGenerationNumbers.length; i++) {
            baseStatGenerationNumbers[i] = String.valueOf(j);
            j++;
        }
        pbsUpdateComboBox.setModel(new DefaultComboBoxModel<>(baseStatGenerationNumbers));

        String[] moveGenerationNumbers = new String[GlobalConstants.HIGHEST_POKEMON_GEN - romHandler.generationOfPokemon()];
        j = romHandler.generationOfPokemon() + 1;
        for (int i = 0; i < moveGenerationNumbers.length; i++) {
            moveGenerationNumbers[i] = String.valueOf(j);
            j++;
        }
        mdUpdateComboBox.setModel(new DefaultComboBoxModel<>(moveGenerationNumbers));


        tpComboBox.setModel(new DefaultComboBoxModel<>(getTrainerSettingsForGeneration(romHandler.generationOfPokemon())));
        tpComboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JComponent comp = (JComponent) super.getListCellRendererComponent(list,
                        value, index, isSelected, cellHasFocus);

                if (index >= 0 && value != null) {
                    list.setToolTipText(bundle.getString(trainerSettingToolTips.get(trainerSettings.indexOf(value))));
                }
                return comp;
            }
        });
    }

    private void initExtendedControls() {
        genPresetComboBox.setModel(new DefaultComboBoxModel<>(new ComboOption[] {
                new ComboOption(0, bundle.getString("GUI.genPreset.placeholder")),
                new ComboOption(1, bundle.getString("GUI.genPreset.nuzlocke")),
                new ComboOption(2, bundle.getString("GUI.genPreset.hardcore")),
                new ComboOption(3, bundle.getString("GUI.genPreset.chaos")),
                new ComboOption(4, bundle.getString("GUI.genPreset.vanillaPlus"))
        }));

        genIntroModComboBox.setModel(new DefaultComboBoxModel<>(new ComboOption[] {
                new ComboOption(Settings.IntroPokemonMod.UNCHANGED.ordinal(), bundle.getString("GUI.genIntro.unchanged")),
                new ComboOption(Settings.IntroPokemonMod.RANDOM.ordinal(), bundle.getString("GUI.genIntro.random")),
                new ComboOption(Settings.IntroPokemonMod.FIRST_STARTER.ordinal(), bundle.getString("GUI.genIntro.firstStarter")),
                new ComboOption(Settings.IntroPokemonMod.CUSTOM.ordinal(), bundle.getString("GUI.genIntro.custom"))
        }));

        wpEvoStageComboBox.setModel(new DefaultComboBoxModel<>(new ComboOption[] {
                new ComboOption(Settings.WildEvolutionStageMod.UNCHANGED.ordinal(), bundle.getString("GUI.wpEvoStage.unchanged")),
                new ComboOption(Settings.WildEvolutionStageMod.FIRST_STAGE_ONLY.ordinal(), bundle.getString("GUI.wpEvoStage.firstOnly")),
                new ComboOption(Settings.WildEvolutionStageMod.MATCH_ORIGINAL_STAGE.ordinal(), bundle.getString("GUI.wpEvoStage.matchOriginal"))
        }));

        for (int i = 0; i < 3; i++) {
            spFilterEvoCombos[i].setModel(new DefaultComboBoxModel<>(new ComboOption[] {
                    new ComboOption(0, bundle.getString("GUI.spFilterEvo.any")),
                    new ComboOption(1, bundle.getString("GUI.spFilterEvo.none")),
                    new ComboOption(2, bundle.getString("GUI.spFilterEvo.one")),
                    new ComboOption(3, bundle.getString("GUI.spFilterEvo.twoPlus")),
                    new ComboOption(4, bundle.getString("GUI.spFilterEvo.atLeastOne"))
            }));
        }

        ComboOption[] foeStageOpts = new ComboOption[] {
                new ComboOption(Settings.TrainerEvolutionStageMod.UNCHANGED.ordinal(), bundle.getString("GUI.foeEvoStage.unchanged")),
                new ComboOption(Settings.TrainerEvolutionStageMod.KEEP_BASE_AND_SINGLE.ordinal(), bundle.getString("GUI.foeEvoStage.baseAndSingle")),
                new ComboOption(Settings.TrainerEvolutionStageMod.MATCH_ALL_STAGES.ordinal(), bundle.getString("GUI.foeEvoStage.matchAll"))
        };
        tpEvoStageComboBox.setModel(new DefaultComboBoxModel<>(foeStageOpts.clone()));
        totpEvoStageComboBox.setModel(new DefaultComboBoxModel<>(foeStageOpts.clone()));

        isSwitchingLanguage = true;
        try {
            genLangComboBox.setModel(new DefaultComboBoxModel<>(new String[] {
                    bundle.getString("GUI.genLang.it"),
                    bundle.getString("GUI.genLang.en")
            }));
            genLangComboBox.setSelectedIndex("en".equalsIgnoreCase(configuredLanguage) ? 1 : 0);
        } finally {
            isSwitchingLanguage = false;
        }
    }

    private void setAllCustomStartersRandom() {
        spCustomRadioButton.setSelected(true);
        spComboBox1.setSelectedIndex(0);
        spComboBox2.setSelectedIndex(0);
        if (spComboBox3.isVisible()) {
            spComboBox3.setSelectedIndex(0);
        }
        enableOrDisableSubControls();
    }

    private void onLanguageSelectionChanged() {
        if (isSwitchingLanguage) {
            return;
        }
        String newLang = genLangComboBox.getSelectedIndex() == 1 ? "en" : "it";
        if (newLang.equalsIgnoreCase(configuredLanguage)) {
            return;
        }
        configuredLanguage = newLang;
        attemptWriteConfig();
        Locale.setDefault("en".equalsIgnoreCase(configuredLanguage) ? Locale.ENGLISH : Locale.ITALIAN);
        ResourceBundle.clearCache();

        final RomHandler savedRom = this.romHandler;
        Settings capturedSettings = null;
        if (savedRom != null) {
            try {
                capturedSettings = createSettingsFromState(FileFunctions.getCustomNames());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        final Settings savedSettings = capturedSettings;

        SwingUtilities.invokeLater(() -> {
            JFrame oldFrame = frame;
            Point oldLoc = oldFrame != null ? oldFrame.getLocation() : null;
            frame = new JFrame("NewRandomizerGUI");
            NewRandomizerGUI freshGui = new NewRandomizerGUI();
            freshGui.initialPopup = false;
            frame.setContentPane(freshGui.mainPanel);
            frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            if (savedRom != null) {
                freshGui.romHandler = savedRom;
                freshGui.romLoaded();
                if (savedSettings != null) {
                    freshGui.restoreStateFromSettings(savedSettings);
                }
            }
            frame.pack();
            if (oldLoc != null) {
                frame.setLocation(oldLoc);
            } else {
                frame.setLocationRelativeTo(null);
            }
            frame.setVisible(true);
            if (oldFrame != null) {
                oldFrame.dispose();
            }
        });
    }

    private static void applyConfiguredLocaleFromDisk() {
        String lang = "it";
        File fh = new File(SysConstants.ROOT_PATH + "config.ini");
        if (fh.exists() && fh.canRead()) {
            try (Scanner sc = new Scanner(fh, "UTF-8")) {
                while (sc.hasNextLine()) {
                    String q = sc.nextLine().trim();
                    if (q.contains("//")) {
                        q = q.substring(0, q.indexOf("//")).trim();
                    }
                    if (!q.isEmpty() && q.contains("=")) {
                        String[] tokens = q.split("=", 2);
                        if (tokens[0].trim().equalsIgnoreCase("language")) {
                            String v = tokens[1].trim().toLowerCase(Locale.ENGLISH);
                            if ("en".equals(v) || "it".equals(v)) {
                                lang = v;
                            }
                        }
                    }
                }
            } catch (Exception ignored) {
            }
        }
        configuredLanguage = lang;
        Locale.setDefault("en".equals(configuredLanguage) ? Locale.ENGLISH : Locale.ITALIAN);
        ResourceBundle.clearCache();
    }

    private int getSelectedOptionValue(JComboBox<ComboOption> comboBox) {
        Object sel = comboBox.getSelectedItem();
        if (sel instanceof ComboOption) {
            return ((ComboOption) sel).value;
        }
        return 0;
    }

    private void selectOptionValue(JComboBox<ComboOption> comboBox, int value) {
        for (int i = 0; i < comboBox.getItemCount(); i++) {
            ComboOption opt = comboBox.getItemAt(i);
            if (opt != null && opt.value == value) {
                comboBox.setSelectedIndex(i);
                return;
            }
        }
        if (comboBox.getItemCount() > 0) {
            comboBox.setSelectedIndex(0);
        }
    }

    private String getLocalizedTypeName(Type type) {
        if (type == null) {
            return "";
        }
        String key = "GUI.type." + type.name();
        if (bundle.containsKey(key)) {
            return bundle.getString(key);
        }
        return type.camelCase();
    }

    private void applySelectedPreset() {
        if (romHandler == null) {
            return;
        }
        int presetId = getSelectedOptionValue(genPresetComboBox);
        String presetName = applyQuickPreset(presetId);
        if (presetName != null) {
            JOptionPane.showMessageDialog(frame,
                    String.format(bundle.getString("GUI.genPreset.appliedMessage"), presetName),
                    bundle.getString("GUI.genPreset.appliedTitle"),
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private String applyQuickPreset(int presetId) {
        if (romHandler == null || presetId <= 0) {
            return null;
        }
        int gen = romHandler.generationOfPokemon();
        Settings preset = new Settings();
        preset.setCustomStarters(new int[] { 1, 1, 1 });
        preset.setBanIrregularAltFormes(gen >= 4);

        String presetName = "";
        switch (presetId) {
            case 1: // Classic Nuzlocke
                presetName = bundle.getString("GUI.genPreset.nuzlocke");
                preset.setExportLevelCaps(true);
                preset.setChangeImpossibleEvolutions(true);
                preset.setMakeEvolutionsEasier(true);
                preset.setStartersMod(Settings.StartersMod.RANDOM_TRIANGLE);
                preset.setRandomizeStartersHeldItems(romHandler.supportsStarterHeldItems());
                preset.setBanBadRandomStarterHeldItems(romHandler.supportsStarterHeldItems());
                preset.setStaticPokemonMod(false, true, false, false);
                preset.setLimitMainGameLegendaries(romHandler.hasMainGameLegendaries());
                preset.setWildPokemonMod(false, false, true, false);
                preset.setWildPokemonRestrictionMod(false, true, false, false);
                preset.setWildKeepLegendariesSeparate(true);
                preset.setWildEvolutionStageMod(Settings.WildEvolutionStageMod.MATCH_ORIGINAL_STAGE);
                preset.setBlockWildLegendaries(true);
                preset.setUseMinimumCatchRate(true);
                preset.setMinimumCatchRateLevel(2);
                preset.setTrainersMod(false, true, false, false, false, false);
                preset.setTrainersUsePokemonOfSimilarStrength(true);
                preset.setTrainersBlockLegendaries(true);
                preset.setTrainersBlockEarlyWonderGuard(true);
                preset.setRivalCarriesStarterThroughout(true);
                preset.setTrainersForceFullyEvolved(true);
                preset.setTrainersForceFullyEvolvedLevel(38);
                preset.setBetterTrainerMovesets(gen >= 3);
                preset.setTrainersKeepLegendariesSeparate(true);
                preset.setTrainerEvolutionStageMod(Settings.TrainerEvolutionStageMod.KEEP_BASE_AND_SINGLE);
                preset.setEarlyGameMoveSafety(true);
                preset.setFieldItemsMod(false, false, false, true);
                preset.setBanBadRandomFieldItems(true);
                if (gen == 7) {
                    preset.setTotemPokemonMod(false, false, true);
                    preset.setAllyPokemonMod(false, false, true);
                    preset.setAuraMod(false, false, true);
                    preset.setTotemsKeepLegendariesSeparate(true);
                    preset.setTotemEvolutionStageMod(Settings.TrainerEvolutionStageMod.KEEP_BASE_AND_SINGLE);
                }
                if (romHandler.supportsIntroPokemonSelection()) {
                    preset.setIntroPokemonMod(Settings.IntroPokemonMod.FIRST_STARTER);
                }
                break;

            case 2: // Hardcore Anti-Grind
                presetName = bundle.getString("GUI.genPreset.hardcore");
                preset.setExportLevelCaps(true);
                preset.setChangeImpossibleEvolutions(true);
                preset.setMakeEvolutionsEasier(true);
                preset.setRemoveTimeBasedEvolutions(true);
                preset.setStandardizeEXPCurves(true);
                preset.setSelectedEXPCurve(ExpCurve.MEDIUM_FAST);
                preset.setExpCurveMod(false, true, false);
                preset.setStartersMod(Settings.StartersMod.RANDOM_WITH_TWO_EVOLUTIONS);
                preset.setStaticPokemonMod(false, false, false, true);
                preset.setLimit600(true);
                preset.setLimitMainGameLegendaries(romHandler.hasMainGameLegendaries());
                preset.setWildPokemonMod(false, true, false, false);
                preset.setWildPokemonRestrictionMod(false, true, false, false);
                preset.setWildKeepLegendariesSeparate(true);
                preset.setWildEvolutionStageMod(Settings.WildEvolutionStageMod.FIRST_STAGE_ONLY);
                preset.setBlockWildLegendaries(true);
                preset.setUseMinimumCatchRate(true);
                preset.setMinimumCatchRateLevel(3);
                preset.setTrainersMod(false, false, true, false, false, false);
                preset.setTrainersUsePokemonOfSimilarStrength(true);
                preset.setTrainersBlockLegendaries(true);
                preset.setTrainersBlockEarlyWonderGuard(true);
                preset.setRivalCarriesStarterThroughout(true);
                preset.setTrainersForceFullyEvolved(true);
                preset.setTrainersForceFullyEvolvedLevel(35);
                preset.setBetterTrainerMovesets(gen >= 3);
                preset.setAdditionalBossTrainerPokemon(gen >= 3 ? 1 : 0);
                preset.setTrainersLevelModified(true);
                preset.setTrainersLevelModifier(10);
                preset.setTrainersKeepLegendariesSeparate(true);
                preset.setTrainerEvolutionStageMod(Settings.TrainerEvolutionStageMod.MATCH_ALL_STAGES);
                preset.setMovesetsMod(false, true, false, false);
                preset.setEarlyGameMoveSafety(true);
                preset.setBlockBrokenMovesetMoves(true);
                preset.setReorderDamagingMoves(true);
                preset.setStartWithGuaranteedMoves(romHandler.supportsFourStartingMoves());
                preset.setGuaranteedMoveCount(4);
                preset.setMovesetsForceGoodDamaging(true);
                preset.setMovesetsGoodDamagingPercent(80);
                preset.setTmsMod(false, true);
                preset.setTmsHmsCompatibilityMod(false, true, false, false);
                preset.setTmLevelUpMoveSanity(true);
                preset.setKeepFieldMoveTMs(true);
                preset.setTmsForceGoodDamaging(true);
                preset.setTmsGoodDamagingPercent(80);
                preset.setBlockBrokenTMMoves(true);
                preset.setTmsFollowEvolutions(true);
                if (gen == 7) {
                    preset.setTotemPokemonMod(false, false, true);
                    preset.setAllyPokemonMod(false, false, true);
                    preset.setAuraMod(false, true, false);
                    preset.setTotemLevelsModified(true);
                    preset.setTotemLevelModifier(10);
                    preset.setTotemsKeepLegendariesSeparate(true);
                    preset.setTotemEvolutionStageMod(Settings.TrainerEvolutionStageMod.MATCH_ALL_STAGES);
                }
                if (romHandler.hasShopRandomization()) {
                    preset.setShopItemsMod(false, false, true);
                    preset.setBanBadRandomShopItems(true);
                    preset.setBanOPShopItems(true);
                    preset.setBalanceShopPrices(true);
                    preset.setGuaranteeTMItems(true);
                }
                preset.setFieldItemsMod(false, false, true, false);
                preset.setBanBadRandomFieldItems(true);
                preset.setIntroPokemonMod(Settings.IntroPokemonMod.RANDOM);
                break;

            case 3: // Caos Totale
                presetName = bundle.getString("GUI.genPreset.chaos");
                preset.setBanIrregularAltFormes(false);
                preset.setExportLevelCaps(false);
                preset.setBaseStatisticsMod(false, false, true);
                preset.setBaseStatsFollowEvolutions(true);
                preset.setTypesMod(false, true, false);
                if (gen >= 3) {
                    preset.setAbilitiesMod(false, true);
                    preset.setBanTrappingAbilities(true);
                    preset.setBanNegativeAbilities(true);
                    preset.setBanBadAbilities(true);
                    preset.setAllowWonderGuard(false);
                }
                preset.setEvolutionsMod(false, true, false);
                preset.setEvosMaxThreeStages(true);
                preset.setEvosForceChange(true);
                preset.setStartersMod(Settings.StartersMod.COMPLETELY_RANDOM);
                preset.setAllowStarterAltFormes(romHandler.hasStarterAltFormes());
                preset.setRandomizeStartersHeldItems(romHandler.supportsStarterHeldItems());
                preset.setStaticPokemonMod(false, false, true, false);
                preset.setAllowStaticAltFormes(romHandler.hasStaticAltFormes());
                preset.setWildPokemonMod(false, true, false, false);
                preset.setWildPokemonRestrictionMod(true, false, false, false);
                preset.setBlockWildLegendaries(false);
                preset.setAllowWildAltFormes(romHandler.hasWildAltFormes());
                preset.setRandomizeWildPokemonHeldItems(gen != 1);
                preset.setTrainersMod(false, true, false, false, false, false);
                preset.setTrainersBlockLegendaries(false);
                preset.setTrainersBlockEarlyWonderGuard(true);
                preset.setAllowTrainerAlternateFormes(romHandler.hasFunctionalFormes());
                preset.setRandomizeTrainerNames(true);
                preset.setRandomizeTrainerClassNames(true);
                preset.setShinyChance(gen >= 7);
                preset.setMovesetsMod(false, false, true, false);
                preset.setEarlyGameMoveSafety(true);
                preset.setBlockBrokenMovesetMoves(true);
                preset.setStartWithGuaranteedMoves(romHandler.supportsFourStartingMoves());
                preset.setGuaranteedMoveCount(4);
                preset.setInGameTradesMod(false, false, true);
                preset.setRandomizeInGameTradesItems(gen != 1);
                preset.setRandomizeInGameTradesIVs(gen != 1);
                preset.setTmsMod(false, true);
                preset.setTmsHmsCompatibilityMod(false, false, true, false);
                if (romHandler.hasMoveTutors()) {
                    preset.setMoveTutorMovesMod(false, true);
                    preset.setMoveTutorsCompatibilityMod(false, false, true, false);
                }
                preset.setFieldItemsMod(false, false, true, false);
                if (romHandler.hasShopRandomization()) {
                    preset.setShopItemsMod(false, false, true);
                    preset.setGuaranteeTMItems(true);
                    preset.setGuaranteeEvolutionItems(true);
                }
                if (romHandler.abilitiesPerPokemon() > 0) {
                    preset.setPickupItemsMod(false, true);
                }
                if (gen == 7) {
                    preset.setTotemPokemonMod(false, true, false);
                    preset.setAllyPokemonMod(false, true, false);
                    preset.setAuraMod(false, true, false);
                    preset.setRandomizeTotemHeldItems(true);
                }
                preset.setIntroPokemonMod(Settings.IntroPokemonMod.RANDOM);
                break;

            case 4: // Vanilla+
                presetName = bundle.getString("GUI.genPreset.vanillaPlus");
                preset.setExportLevelCaps(true);
                preset.setChangeImpossibleEvolutions(true);
                preset.setMakeEvolutionsEasier(true);
                preset.setRemoveTimeBasedEvolutions(true);
                preset.setEarlyGameMoveSafety(true);
                preset.setUseMinimumCatchRate(true);
                preset.setMinimumCatchRateLevel(1);
                if (gen < 7) {
                    preset.setFullHMCompat(true);
                }
                int availTweaks = romHandler.miscTweaksAvailable();
                int qolTweaks = MiscTweak.BW_EXP_PATCH.getValue()
                        | MiscTweak.FASTEST_TEXT.getValue()
                        | MiscTweak.RUNNING_SHOES_INDOORS.getValue()
                        | MiscTweak.RUN_WITHOUT_RUNNING_SHOES.getValue()
                        | MiscTweak.FASTER_HP_AND_EXP_BARS.getValue()
                        | MiscTweak.UPDATE_TYPE_EFFECTIVENESS.getValue();
                preset.setCurrentMiscTweaks(availTweaks & qolTweaks);
                preset.setIntroPokemonMod(Settings.IntroPokemonMod.UNCHANGED);
                break;

            default:
                return null;
        }

        preset.tweakForRom(romHandler);
        restoreStateFromSettings(preset);
        return presetName;
    }

    private ImageIcon makeMascotIcon() {
        try {
            BufferedImage handlerImg = romHandler.getMascotImage();

            if (handlerImg == null) {
                return emptyIcon;
            }

            BufferedImage nImg = new BufferedImage(128, 128, BufferedImage.TYPE_INT_ARGB);
            int hW = handlerImg.getWidth();
            int hH = handlerImg.getHeight();
            nImg.getGraphics().drawImage(handlerImg, 64 - hW / 2, 64 - hH / 2, frame);
            return new ImageIcon(nImg);
        } catch (Exception ex) {
            return emptyIcon;
        }
    }

    /** Loads and sharp-scales the GAS1312 pixel-art logo for the GUI footer bar. */
    private ImageIcon makeGasLogoIcon(int targetHeight) {
        try (InputStream is = getClass().getResourceAsStream("/com/dabomstew/pkrandom/newgui/gaslogo3.png")) {
            if (is == null) {
                return null;
            }
            BufferedImage src = ImageIO.read(is);
            if (src == null || src.getWidth() <= 0 || src.getHeight() <= 0) {
                return null;
            }
            int targetWidth = Math.max(1, (int) Math.round((double) src.getWidth() * targetHeight / src.getHeight()));
            BufferedImage scaled = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = scaled.createGraphics();
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
            g2.drawImage(src, 0, 0, targetWidth, targetHeight, null);
            g2.dispose();
            return new ImageIcon(scaled);
        } catch (Exception ex) {
            return null;
        }
    }

    private void checkCustomNames() {
        String[] cnamefiles = new String[] { SysConstants.tnamesFile, SysConstants.tclassesFile,
                SysConstants.nnamesFile };

        boolean foundFile = false;
        for (int file = 0; file < 3; file++) {
            File currentFile = new File(SysConstants.ROOT_PATH + cnamefiles[file]);
            if (currentFile.exists()) {
                foundFile = true;
                break;
            }
        }

        if (foundFile) {
            int response = JOptionPane.showConfirmDialog(frame,
                    bundle.getString("GUI.convertNameFilesDialog.text"),
                    bundle.getString("GUI.convertNameFilesDialog.title"), JOptionPane.YES_NO_OPTION);
            if (response == JOptionPane.YES_OPTION) {
                try {
                    CustomNamesSet newNamesData = CustomNamesSet.importOldNames();
                    byte[] data = newNamesData.getBytes();
                    FileFunctions.writeBytesToFile(SysConstants.customNamesFile, data);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, bundle.getString("GUI.convertNameFilesFailed"));
                }
            }

            haveCheckedCustomNames = true;
            attemptWriteConfig();
        }

    }

    private void attemptReadConfig() {
        // Things that should be true by default should be manually set here
        unloadGameOnSuccess = true;
        batchRandomizationSettings = new BatchRandomizationSettings();
        File fh = new File(SysConstants.ROOT_PATH + "config.ini");
        if (!fh.exists() || !fh.canRead()) {
            return;
        }

        try {
            Scanner sc = new Scanner(fh, "UTF-8");
            boolean isReadingUpdates = false;
            while (sc.hasNextLine()) {
                String q = sc.nextLine().trim();
                if (q.contains("//")) {
                    q = q.substring(0, q.indexOf("//")).trim();
                }
                if (q.equals("[Game Updates]")) {
                    isReadingUpdates = true;
                    continue;
                }
                if (!q.isEmpty()) {
                    String[] tokens = q.split("=", 2);
                    if (tokens.length == 2) {
                        String key = tokens[0].trim();
                        if (isReadingUpdates) {
                            gameUpdates.put(key, tokens[1]);
                        }
                        if (key.equalsIgnoreCase("checkedcustomnames172")) {
                            haveCheckedCustomNames = Boolean.parseBoolean(tokens[1].trim());
                        }
                        if (key.equals("firststart")) {
                            String val = tokens[1];
                            if (val.equals(Version.VERSION_STRING)) {
                                initialPopup = false;
                            }
                        }
                        if (key.equals("unloadgameonsuccess")) {
                            unloadGameOnSuccess = Boolean.parseBoolean(tokens[1].trim());
                        }
                        if (key.equals("showinvalidrompopup")) {
                            showInvalidRomPopup = Boolean.parseBoolean(tokens[1].trim());
                        }
                        if (key.equalsIgnoreCase("language")) {
                            String lv = tokens[1].trim().toLowerCase(Locale.ENGLISH);
                            if ("en".equals(lv) || "it".equals(lv)) {
                                configuredLanguage = lv;
                            }
                        }
                        if (key.equals("batchrandomization.enabled")) {
                            batchRandomizationSettings.setBatchRandomizationEnabled(Boolean.parseBoolean(tokens[1].trim()));
                        }
                        if (key.equals("batchrandomization.generatelogfiles")){
                            batchRandomizationSettings.setGenerateLogFile(Boolean.parseBoolean(tokens[1].trim()));
                        }
                        if (key.equals("batchrandomization.autoadvanceindex")){
                            batchRandomizationSettings.setAutoAdvanceStartingIndex(Boolean.parseBoolean(tokens[1].trim()));
                        }
                        if (key.equals("batchrandomization.numberofrandomizedroms")){
                            batchRandomizationSettings.setNumberOfRandomizedROMs(Integer.parseInt(tokens[1].trim()));
                        }
                        if (key.equals("batchrandomization.startingindex")){
                            batchRandomizationSettings.setStartingIndex(Integer.parseInt(tokens[1].trim()));
                        }
                        if (key.equals("batchrandomization.filenameprefix")){
                            batchRandomizationSettings.setFileNamePrefix(tokens[1].trim());
                        }
                        if (key.equals("batchrandomization.outputdirectory")){
                            batchRandomizationSettings.setOutputDirectory(tokens[1].trim());
                        }
                    }
                } else if (isReadingUpdates) {
                    isReadingUpdates = false;
                }
            }
            sc.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private boolean attemptWriteConfig() {
        File fh = new File(SysConstants.ROOT_PATH + "config.ini");
        if (fh.exists() && !fh.canWrite()) {
            return false;
        }

        try {
            PrintStream ps = new PrintStream(new FileOutputStream(fh), true, "UTF-8");
            ps.println("checkedcustomnames=true");
            ps.println("checkedcustomnames172=" + haveCheckedCustomNames);
            ps.println("unloadgameonsuccess=" + unloadGameOnSuccess);
            ps.println("showinvalidrompopup=" + showInvalidRomPopup);
            ps.println("language=" + configuredLanguage);
            ps.println(batchRandomizationSettings.toString());
            if (!initialPopup) {
                ps.println("firststart=" + Version.VERSION_STRING);
            }
            if (gameUpdates.size() > 0) {
                ps.println();
                ps.println("[Game Updates]");
                for (Map.Entry<String, String> update : gameUpdates.entrySet()) {
                    ps.format("%s=%s", update.getKey(), update.getValue());
                    ps.println();
                }
            }
            ps.close();
            return true;
        } catch (IOException e) {
            return false;
        }

    }

    private void testForRequiredConfigs() {
        try {
            Utils.testForRequiredConfigs();
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    String.format(bundle.getString("GUI.configFileMissing"), e.getMessage()));
            System.exit(1);
        }
    }

    private ExpCurve[] getEXPCurvesForGeneration(int generation) {
        ExpCurve[] result;
        if (generation < 3) {
            result = new ExpCurve[]{ ExpCurve.MEDIUM_FAST, ExpCurve.MEDIUM_SLOW, ExpCurve.FAST, ExpCurve.SLOW };
        } else {
            result = new ExpCurve[]{ ExpCurve.MEDIUM_FAST, ExpCurve.MEDIUM_SLOW, ExpCurve.FAST, ExpCurve.SLOW, ExpCurve.ERRATIC, ExpCurve.FLUCTUATING };
        }
        return result;
    }

    private String[] getTrainerSettingsForGeneration(int generation) {
        List<String> result = new ArrayList<>(trainerSettings);
        if (generation != 5) {
            result.remove(bundle.getString("GUI.tpMain3RandomEvenDistributionMainGame.text"));
        }
        return result.toArray(new String[0]);
    }

    private boolean isTrainerSetting(int setting) {
        return trainerSettings.indexOf(tpComboBox.getSelectedItem()) == setting;
    }

    public static void main(String[] args) {
        applyConfiguredLocaleFromDisk();
        String firstCliArg = args.length > 0 ? args[0] : "";
        // invoke as CLI program
        if (firstCliArg.equals("cli")) {
            // snip the "cli" flag arg off the args array and invoke command
            String[] commandArgs = Arrays.copyOfRange(args, 1, args.length);
            int exitCode = CliRandomizer.invoke(commandArgs);
            System.exit(exitCode);
        } else {
            launcherInput = firstCliArg;
            if (launcherInput.equals("please-use-the-launcher")) usedLauncher = true;
            SwingUtilities.invokeLater(() -> {
                frame = new JFrame("NewRandomizerGUI");
                try {
                    String lafName = javax.swing.UIManager.getSystemLookAndFeelClassName();
                    // NEW: Only set Native LaF on windows.
                    if (lafName.equalsIgnoreCase("com.sun.java.swing.plaf.windows.WindowsLookAndFeel")) {
                        javax.swing.UIManager.setLookAndFeel(lafName);
                    }
                } catch (ClassNotFoundException | InstantiationException | UnsupportedLookAndFeelException | IllegalAccessException ex) {
                    java.util.logging.Logger.getLogger(NewRandomizerGUI.class.getName()).log(java.util.logging.Level.SEVERE, null,
                            ex);
                }
                frame.setContentPane(new NewRandomizerGUI().mainPanel);
                frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
                frame.pack();
                frame.setVisible(true);
            });
        }
    }

    private void $$$setupUI$$$() {
        JLabel jLabel;
        JButton jButton;
        JButton jButton2;
        JLabel jLabel2;
        JLabel jLabel3;
        JLabel jLabel4;
        JButton jButton3;
        JButton jButton4;
        JButton jButton5;
        JButton jButton6;
        JCheckBox jCheckBox;
        JCheckBox jCheckBox2;
        JCheckBox jCheckBox3;
        JCheckBox jCheckBox4;
        JCheckBox jCheckBox5;
        JCheckBox jCheckBox6;
        JCheckBox jCheckBox7;
        JCheckBox jCheckBox8;
        JCheckBox jCheckBox9;
        JLabel jLabel5;
        JCheckBox jCheckBox10;
        JCheckBox jCheckBox11;
        JCheckBox jCheckBox12;
        JCheckBox jCheckBox13;
        JCheckBox jCheckBox14;
        JCheckBox jCheckBox15;
        JCheckBox jCheckBox16;
        JCheckBox jCheckBox17;
        JCheckBox jCheckBox18;
        JCheckBox jCheckBox19;
        JCheckBox jCheckBox20;
        JCheckBox jCheckBox21;
        JCheckBox jCheckBox22;
        JCheckBox jCheckBox23;
        JPanel jPanel;
        JPanel jPanel2;
        JCheckBox jCheckBox24;
        JRadioButton jRadioButton;
        JRadioButton jRadioButton2;
        JPanel jPanel3;
        JCheckBox jCheckBox25;
        JCheckBox jCheckBox26;
        JCheckBox jCheckBox27;
        JCheckBox jCheckBox28;
        JCheckBox jCheckBox29;
        JCheckBox jCheckBox30;
        JRadioButton jRadioButton3;
        JRadioButton jRadioButton4;
        JRadioButton jRadioButton5;
        JPanel jPanel4;
        JCheckBox jCheckBox31;
        JRadioButton jRadioButton6;
        JRadioButton jRadioButton7;
        JRadioButton jRadioButton8;
        JRadioButton jRadioButton9;
        JLabel jLabel6;
        JCheckBox jCheckBox32;
        JCheckBox jCheckBox33;
        JRadioButton jRadioButton10;
        JRadioButton jRadioButton11;
        JRadioButton jRadioButton12;
        JRadioButton jRadioButton13;
        JPanel jPanel5;
        JCheckBox jCheckBox34;
        JCheckBox jCheckBox35;
        JCheckBox jCheckBox36;
        JSlider jSlider;
        JRadioButton jRadioButton14;
        JRadioButton jRadioButton15;
        JPanel jPanel6;
        JPanel jPanel7;
        JCheckBox jCheckBox37;
        JCheckBox jCheckBox38;
        JCheckBox jCheckBox39;
        JRadioButton jRadioButton16;
        JRadioButton jRadioButton17;
        JRadioButton jRadioButton18;
        JRadioButton jRadioButton19;
        JSlider jSlider2;
        JCheckBox jCheckBox40;
        JCheckBox jCheckBox41;
        JCheckBox jCheckBox42;
        JRadioButton jRadioButton20;
        JRadioButton jRadioButton21;
        JCheckBox jCheckBox43;
        JSlider jSlider3;
        JSlider jSlider4;
        JCheckBox jCheckBox44;
        JCheckBox jCheckBox45;
        JCheckBox jCheckBox46;
        JCheckBox jCheckBox47;
        JCheckBox jCheckBox48;
        JCheckBox jCheckBox49;
        JCheckBox jCheckBox50;
        JRadioButton jRadioButton22;
        JRadioButton jRadioButton23;
        JRadioButton jRadioButton24;
        JRadioButton jRadioButton25;
        JRadioButton jRadioButton26;
        JRadioButton jRadioButton27;
        JRadioButton jRadioButton28;
        JRadioButton jRadioButton29;
        JRadioButton jRadioButton30;
        JRadioButton jRadioButton31;
        JCheckBox jCheckBox51;
        JCheckBox jCheckBox52;
        JCheckBox jCheckBox53;
        JSlider jSlider5;
        JRadioButton jRadioButton32;
        JRadioButton jRadioButton33;
        JRadioButton jRadioButton34;
        JPanel jPanel8;
        JRadioButton jRadioButton35;
        JRadioButton jRadioButton36;
        JRadioButton jRadioButton37;
        JPanel jPanel9;
        JRadioButton jRadioButton38;
        JPanel jPanel10;
        JCheckBox jCheckBox54;
        JCheckBox jCheckBox55;
        JCheckBox jCheckBox56;
        JCheckBox jCheckBox57;
        JCheckBox jCheckBox58;
        JCheckBox jCheckBox59;
        JCheckBox jCheckBox60;
        JLabel jLabel7;
        JSpinner jSpinner;
        JSpinner jSpinner2;
        JSpinner jSpinner3;
        JCheckBox jCheckBox61;
        JCheckBox jCheckBox62;
        JCheckBox jCheckBox63;
        JLabel jLabel8;
        JCheckBox jCheckBox64;
        JComboBox jComboBox;
        JSpinner jSpinner4;
        JCheckBox jCheckBox65;
        JCheckBox jCheckBox66;
        JCheckBox jCheckBox67;
        JCheckBox jCheckBox68;
        JCheckBox jCheckBox69;
        JCheckBox jCheckBox70;
        JCheckBox jCheckBox71;
        JCheckBox jCheckBox72;
        JSlider jSlider6;
        JSlider jSlider7;
        JCheckBox jCheckBox73;
        JCheckBox jCheckBox74;
        JCheckBox jCheckBox75;
        JCheckBox jCheckBox76;
        JCheckBox jCheckBox77;
        JCheckBox jCheckBox78;
        JSlider jSlider8;
        JSlider jSlider9;
        JCheckBox jCheckBox79;
        JCheckBox jCheckBox80;
        JCheckBox jCheckBox81;
        JCheckBox jCheckBox82;
        JRadioButton jRadioButton39;
        JRadioButton jRadioButton40;
        JRadioButton jRadioButton41;
        JRadioButton jRadioButton42;
        JCheckBox jCheckBox83;
        JCheckBox jCheckBox84;
        JCheckBox jCheckBox85;
        JCheckBox jCheckBox86;
        JCheckBox jCheckBox87;
        JCheckBox jCheckBox88;
        JCheckBox jCheckBox89;
        JCheckBox jCheckBox90;
        JCheckBox jCheckBox91;
        JCheckBox jCheckBox92;
        JRadioButton jRadioButton43;
        JRadioButton jRadioButton44;
        JRadioButton jRadioButton45;
        JCheckBox jCheckBox93;
        JCheckBox jCheckBox94;
        JCheckBox jCheckBox95;
        JCheckBox jCheckBox96;
        JSlider jSlider10;
        JCheckBox jCheckBox97;
        JCheckBox jCheckBox98;
        JRadioButton jRadioButton46;
        JRadioButton jRadioButton47;
        JRadioButton jRadioButton48;
        JRadioButton jRadioButton49;
        JCheckBox jCheckBox99;
        JCheckBox jCheckBox100;
        JCheckBox jCheckBox101;
        JRadioButton jRadioButton50;
        JRadioButton jRadioButton51;
        JRadioButton jRadioButton52;
        JRadioButton jRadioButton53;
        JRadioButton jRadioButton54;
        JCheckBox jCheckBox102;
        JCheckBox jCheckBox103;
        JCheckBox jCheckBox104;
        JCheckBox jCheckBox105;
        JCheckBox jCheckBox106;
        JCheckBox jCheckBox107;
        JCheckBox jCheckBox108;
        JCheckBox jCheckBox109;
        JRadioButton jRadioButton55;
        JRadioButton jRadioButton56;
        JCheckBox jCheckBox110;
        JCheckBox jCheckBox111;
        JCheckBox jCheckBox112;
        JCheckBox jCheckBox113;
        JCheckBox jCheckBox114;
        JCheckBox jCheckBox115;
        JCheckBox jCheckBox116;
        JCheckBox jCheckBox117;
        JRadioButton jRadioButton57;
        JRadioButton jRadioButton58;
        JPanel jPanel11;
        JCheckBox jCheckBox118;
        JCheckBox jCheckBox119;
        JRadioButton jRadioButton59;
        JRadioButton jRadioButton60;
        JRadioButton jRadioButton61;
        JRadioButton jRadioButton62;
        JRadioButton jRadioButton63;
        JCheckBox jCheckBox120;
        JComboBox jComboBox2;
        JCheckBox jCheckBox121;
        JCheckBox jCheckBox122;
        JCheckBox jCheckBox123;
        JCheckBox jCheckBox124;
        JRadioButton jRadioButton64;
        JRadioButton jRadioButton65;
        JRadioButton jRadioButton66;
        JRadioButton jRadioButton67;
        JTabbedPane jTabbedPane;
        JLabel jLabel9;
        JLabel jLabel10;
        JLabel jLabel11;
        JCheckBox jCheckBox125;
        JButton jButton7;
        JCheckBox jCheckBox126;
        JCheckBox jCheckBox127;
        JPanel jPanel12;
        this.mainPanel = jPanel12 = new JPanel();
        jPanel12.setLayout(new GridBagLayout());
        JPanel jPanel13 = new JPanel();
        jPanel13.setLayout(new GridBagLayout());
        ((Component)jPanel13).setEnabled(true);
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridheight = 5;
        gridBagConstraints.anchor = 18;
        jPanel12.add((Component)jPanel13, gridBagConstraints);
        jPanel13.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.generalOptionsPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel13.getFont()), new Color(-16777216)));
        this.raceModeCheckBox = jCheckBox127 = new JCheckBox();
        ((Component)jCheckBox127).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox127, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.raceModeCheckBox.text"));
        jCheckBox127.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.raceModeCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints2 = new GridBagConstraints();
        gridBagConstraints2.gridx = 0;
        gridBagConstraints2.gridy = 2;
        gridBagConstraints2.gridwidth = 2;
        gridBagConstraints2.anchor = 17;
        gridBagConstraints2.insets = new Insets(0, 0, 0, 30);
        jPanel13.add((Component)jCheckBox127, gridBagConstraints2);
        this.limitPokemonCheckBox = jCheckBox126 = new JCheckBox();
        ((Component)jCheckBox126).setEnabled(false);
        jCheckBox126.setText("");
        jCheckBox126.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.limitPokemonCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints3 = new GridBagConstraints();
        gridBagConstraints3.gridx = 0;
        gridBagConstraints3.gridy = 0;
        gridBagConstraints3.anchor = 17;
        gridBagConstraints3.insets = new Insets(5, 0, 0, 0);
        jPanel13.add((Component)jCheckBox126, gridBagConstraints3);
        this.limitPokemonButton = jButton7 = new JButton();
        ((Component)jButton7).setEnabled(false);
        this.$$$loadButtonText$$$(jButton7, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.limitPokemonCheckBox.text"));
        GridBagConstraints gridBagConstraints4 = new GridBagConstraints();
        gridBagConstraints4.gridx = 1;
        gridBagConstraints4.gridy = 0;
        gridBagConstraints4.fill = 2;
        gridBagConstraints4.insets = new Insets(5, 0, 0, 0);
        jPanel13.add((Component)jButton7, gridBagConstraints4);
        this.noIrregularAltFormesCheckBox = jCheckBox125 = new JCheckBox();
        ((Component)jCheckBox125).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox125, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.noIrregularAltFormesCheckBox.text"));
        jCheckBox125.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.noIrregularAltFormesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints5 = new GridBagConstraints();
        gridBagConstraints5.gridx = 0;
        gridBagConstraints5.gridy = 1;
        gridBagConstraints5.gridwidth = 2;
        gridBagConstraints5.anchor = 17;
        jPanel13.add((Component)jCheckBox125, gridBagConstraints5);

        this.genExportLevelCapsCheckBox = new JCheckBox();
        this.genExportLevelCapsCheckBox.setEnabled(false);
        this.$$$loadButtonText$$$(this.genExportLevelCapsCheckBox, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.genExportLevelCapsCheckBox.text"));
        this.genExportLevelCapsCheckBox.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.genExportLevelCapsCheckBox.toolTipText"));
        GridBagConstraints gbcGenCaps = new GridBagConstraints();
        gbcGenCaps.gridx = 0;
        gbcGenCaps.gridy = 3;
        gbcGenCaps.gridwidth = 2;
        gbcGenCaps.anchor = 17;
        jPanel13.add(this.genExportLevelCapsCheckBox, gbcGenCaps);

        JPanel genPresetRowPanel = new JPanel(new GridBagLayout());
        this.genPresetComboBox = new JComboBox<>();
        this.genPresetComboBox.setEnabled(false);
        this.genPresetComboBox.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.genPresetComboBox.toolTipText"));
        GridBagConstraints gbcPresetCombo = new GridBagConstraints();
        gbcPresetCombo.gridx = 0;
        gbcPresetCombo.gridy = 0;
        gbcPresetCombo.weightx = 1.0;
        gbcPresetCombo.fill = 2;
        genPresetRowPanel.add(this.genPresetComboBox, gbcPresetCombo);
        this.genPresetApplyButton = new JButton();
        this.genPresetApplyButton.setEnabled(false);
        this.$$$loadButtonText$$$(this.genPresetApplyButton, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.genPresetApplyButton.text"));
        this.genPresetApplyButton.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.genPresetApplyButton.toolTipText"));
        GridBagConstraints gbcPresetBtn = new GridBagConstraints();
        gbcPresetBtn.gridx = 1;
        gbcPresetBtn.gridy = 0;
        gbcPresetBtn.insets = new Insets(0, 4, 0, 0);
        genPresetRowPanel.add(this.genPresetApplyButton, gbcPresetBtn);
        GridBagConstraints gbcPresetRow = new GridBagConstraints();
        gbcPresetRow.gridx = 0;
        gbcPresetRow.gridy = 4;
        gbcPresetRow.gridwidth = 2;
        gbcPresetRow.fill = 2;
        gbcPresetRow.insets = new Insets(4, 2, 2, 2);
        jPanel13.add(genPresetRowPanel, gbcPresetRow);

        this.genIntroPanel = new JPanel(new GridBagLayout());
        this.genIntroPanel.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.genIntroPanel.title"), 0, 0, null, null));
        this.genIntroModComboBox = new JComboBox<>();
        this.genIntroModComboBox.setEnabled(false);
        this.genIntroModComboBox.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.genIntroModComboBox.toolTipText"));
        GridBagConstraints gbcIntroMod = new GridBagConstraints();
        gbcIntroMod.gridx = 0;
        gbcIntroMod.gridy = 0;
        gbcIntroMod.weightx = 1.0;
        gbcIntroMod.fill = 2;
        gbcIntroMod.insets = new Insets(2, 2, 2, 2);
        this.genIntroPanel.add(this.genIntroModComboBox, gbcIntroMod);
        this.genIntroCustomComboBox = new JComboBox<>();
        this.genIntroCustomComboBox.setEnabled(false);
        this.genIntroCustomComboBox.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.genIntroCustomComboBox.toolTipText"));
        DefaultComboBoxModel<String> defaultIntroModel = new DefaultComboBoxModel<>();
        defaultIntroModel.addElement("--");
        this.genIntroCustomComboBox.setModel(defaultIntroModel);
        GridBagConstraints gbcIntroCustom = new GridBagConstraints();
        gbcIntroCustom.gridx = 0;
        gbcIntroCustom.gridy = 1;
        gbcIntroCustom.weightx = 1.0;
        gbcIntroCustom.fill = 2;
        gbcIntroCustom.insets = new Insets(0, 2, 2, 2);
        this.genIntroPanel.add(this.genIntroCustomComboBox, gbcIntroCustom);
        GridBagConstraints gbcIntroPanel = new GridBagConstraints();
        gbcIntroPanel.gridx = 0;
        gbcIntroPanel.gridy = 5;
        gbcIntroPanel.gridwidth = 2;
        gbcIntroPanel.fill = 2;
        gbcIntroPanel.insets = new Insets(2, 0, 0, 0);
        jPanel13.add(this.genIntroPanel, gbcIntroPanel);

        JPanel genLangRowPanel = new JPanel(new GridBagLayout());
        this.genLangLabel = new JLabel();
        this.$$$loadLabelText$$$(this.genLangLabel, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.genLangLabel.text"));
        GridBagConstraints gbcLangLbl = new GridBagConstraints();
        gbcLangLbl.gridx = 0;
        gbcLangLbl.gridy = 0;
        gbcLangLbl.anchor = 17;
        gbcLangLbl.insets = new Insets(0, 0, 0, 6);
        genLangRowPanel.add(this.genLangLabel, gbcLangLbl);
        this.genLangComboBox = new JComboBox<>();
        this.genLangComboBox.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.genLangComboBox.toolTipText"));
        GridBagConstraints gbcLangCb = new GridBagConstraints();
        gbcLangCb.gridx = 1;
        gbcLangCb.gridy = 0;
        gbcLangCb.weightx = 1.0;
        gbcLangCb.fill = 2;
        genLangRowPanel.add(this.genLangComboBox, gbcLangCb);
        GridBagConstraints gbcLangRow = new GridBagConstraints();
        gbcLangRow.gridx = 0;
        gbcLangRow.gridy = 6;
        gbcLangRow.gridwidth = 2;
        gbcLangRow.fill = 2;
        gbcLangRow.insets = new Insets(4, 2, 2, 2);
        jPanel13.add(genLangRowPanel, gbcLangRow);
        JPanel jPanel14 = new JPanel();
        GridBagConstraints gridBagConstraints6 = new GridBagConstraints();
        gridBagConstraints6.gridx = 2;
        gridBagConstraints6.gridy = 7;
        gridBagConstraints6.anchor = 17;
        gridBagConstraints6.fill = 3;
        jPanel12.add((Component)jPanel14, gridBagConstraints6);
        JPanel jPanel15 = new JPanel();
        jPanel15.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints7 = new GridBagConstraints();
        gridBagConstraints7.gridx = 4;
        gridBagConstraints7.gridy = 1;
        gridBagConstraints7.gridwidth = 2;
        gridBagConstraints7.gridheight = 3;
        gridBagConstraints7.weightx = 0.1;
        gridBagConstraints7.anchor = 11;
        gridBagConstraints7.fill = 2;
        jPanel12.add((Component)jPanel15, gridBagConstraints7);
        jPanel15.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.romInformationPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel15.getFont()), null));
        JPanel jPanel16 = new JPanel();
        GridBagConstraints gridBagConstraints8 = new GridBagConstraints();
        gridBagConstraints8.gridx = 1;
        gridBagConstraints8.gridy = 0;
        gridBagConstraints8.fill = 2;
        jPanel15.add((Component)jPanel16, gridBagConstraints8);
        this.romNameLabel = jLabel11 = new JLabel();
        jLabel11.setHorizontalAlignment(0);
        this.$$$loadLabelText$$$(jLabel11, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.noRomLoaded"));
        GridBagConstraints gridBagConstraints9 = new GridBagConstraints();
        gridBagConstraints9.gridx = 0;
        gridBagConstraints9.gridy = 0;
        gridBagConstraints9.weightx = 0.1;
        gridBagConstraints9.weighty = 0.1;
        gridBagConstraints9.anchor = 18;
        gridBagConstraints9.insets = new Insets(5, 5, 5, 0);
        jPanel15.add((Component)jLabel11, gridBagConstraints9);
        this.romCodeLabel = jLabel10 = new JLabel();
        jLabel10.setText("");
        GridBagConstraints gridBagConstraints10 = new GridBagConstraints();
        gridBagConstraints10.gridx = 0;
        gridBagConstraints10.gridy = 1;
        gridBagConstraints10.weighty = 0.1;
        gridBagConstraints10.anchor = 17;
        gridBagConstraints10.insets = new Insets(5, 5, 5, 0);
        jPanel15.add((Component)jLabel10, gridBagConstraints10);
        this.romSupportLabel = jLabel9 = new JLabel();
        jLabel9.setText("");
        GridBagConstraints gridBagConstraints11 = new GridBagConstraints();
        gridBagConstraints11.gridx = 0;
        gridBagConstraints11.gridy = 2;
        gridBagConstraints11.weighty = 0.1;
        gridBagConstraints11.anchor = 17;
        gridBagConstraints11.insets = new Insets(5, 5, 5, 0);
        jPanel15.add((Component)jLabel9, gridBagConstraints11);
        this.tabbedPane1 = jTabbedPane = new JTabbedPane();
        jTabbedPane.setTabLayoutPolicy(1);
        jTabbedPane.setTabPlacement(1);
        GridBagConstraints gridBagConstraints12 = new GridBagConstraints();
        gridBagConstraints12.gridx = 1;
        gridBagConstraints12.gridy = 8;
        gridBagConstraints12.gridwidth = 11;
        gridBagConstraints12.weightx = 0.5;
        gridBagConstraints12.weighty = 0.1;
        gridBagConstraints12.fill = 1;
        jPanel12.add((Component)jTabbedPane, gridBagConstraints12);
        JPanel jPanel17 = new JPanel();
        jPanel17.setLayout(new GridBagLayout());
        jTabbedPane.addTab(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pokemonTraitsPanel.title"), null, jPanel17, null);
        JPanel jPanel18 = new JPanel();
        jPanel18.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints13 = new GridBagConstraints();
        gridBagConstraints13.gridx = 1;
        gridBagConstraints13.gridy = 1;
        gridBagConstraints13.gridwidth = 2;
        gridBagConstraints13.weightx = 0.1;
        gridBagConstraints13.anchor = 11;
        gridBagConstraints13.fill = 2;
        gridBagConstraints13.insets = new Insets(5, 0, 0, 0);
        jPanel17.add((Component)jPanel18, gridBagConstraints13);
        jPanel18.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel18.getFont()), null));
        this.pbsUnchangedRadioButton = jRadioButton67 = new JRadioButton();
        ((Component)jRadioButton67).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton67, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsUnchangedRadioButton.text"));
        jRadioButton67.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints14 = new GridBagConstraints();
        gridBagConstraints14.gridx = 1;
        gridBagConstraints14.gridy = 1;
        gridBagConstraints14.weightx = 0.1;
        gridBagConstraints14.anchor = 17;
        jPanel18.add((Component)jRadioButton67, gridBagConstraints14);
        JPanel jPanel19 = new JPanel();
        GridBagConstraints gridBagConstraints15 = new GridBagConstraints();
        gridBagConstraints15.gridx = 6;
        gridBagConstraints15.gridy = 1;
        gridBagConstraints15.fill = 2;
        jPanel18.add((Component)jPanel19, gridBagConstraints15);
        this.pbsShuffleRadioButton = jRadioButton66 = new JRadioButton();
        ((Component)jRadioButton66).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton66, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsShuffleRadioButton.text"));
        jRadioButton66.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsShuffleRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints16 = new GridBagConstraints();
        gridBagConstraints16.gridx = 1;
        gridBagConstraints16.gridy = 2;
        gridBagConstraints16.anchor = 17;
        jPanel18.add((Component)jRadioButton66, gridBagConstraints16);
        this.pbsLegendariesSlowRadioButton = jRadioButton65 = new JRadioButton();
        ((Component)jRadioButton65).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton65, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsLegendariesSlowRadioButton.text"));
        jRadioButton65.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsLegendariesSlowRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints17 = new GridBagConstraints();
        gridBagConstraints17.gridx = 5;
        gridBagConstraints17.gridy = 1;
        gridBagConstraints17.anchor = 17;
        jPanel18.add((Component)jRadioButton65, gridBagConstraints17);
        this.pbsStrongLegendariesSlowRadioButton = jRadioButton64 = new JRadioButton();
        ((Component)jRadioButton64).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton64, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsStrongLegendariesSlowRadioButton.text"));
        jRadioButton64.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsStrongLegendariesSlowRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints18 = new GridBagConstraints();
        gridBagConstraints18.gridx = 5;
        gridBagConstraints18.gridy = 2;
        gridBagConstraints18.anchor = 17;
        jPanel18.add((Component)jRadioButton64, gridBagConstraints18);
        this.pbsStandardizeEXPCurvesCheckBox = jCheckBox124 = new JCheckBox();
        ((Component)jCheckBox124).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox124, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsStandardizeEXPCurvesCheckBox.text"));
        jCheckBox124.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsStandardizeEXPCurvesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints19 = new GridBagConstraints();
        gridBagConstraints19.gridx = 4;
        gridBagConstraints19.gridy = 1;
        gridBagConstraints19.anchor = 17;
        jPanel18.add((Component)jCheckBox124, gridBagConstraints19);
        this.pbsFollowEvolutionsCheckBox = jCheckBox123 = new JCheckBox();
        ((Component)jCheckBox123).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox123, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsFollowEvolutionsCheckBox.text"));
        jCheckBox123.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsFollowEvolutionsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints20 = new GridBagConstraints();
        gridBagConstraints20.gridx = 2;
        gridBagConstraints20.gridy = 1;
        gridBagConstraints20.anchor = 17;
        jPanel18.add((Component)jCheckBox123, gridBagConstraints20);
        JPanel jPanel20 = new JPanel();
        GridBagConstraints gridBagConstraints21 = new GridBagConstraints();
        gridBagConstraints21.gridx = 0;
        gridBagConstraints21.gridy = 1;
        gridBagConstraints21.fill = 2;
        jPanel18.add((Component)jPanel20, gridBagConstraints21);
        JPanel jPanel21 = new JPanel();
        GridBagConstraints gridBagConstraints22 = new GridBagConstraints();
        gridBagConstraints22.gridx = 0;
        gridBagConstraints22.gridy = 5;
        gridBagConstraints22.fill = 3;
        jPanel18.add((Component)jPanel21, gridBagConstraints22);
        JPanel jPanel22 = new JPanel();
        GridBagConstraints gridBagConstraints23 = new GridBagConstraints();
        gridBagConstraints23.gridx = 0;
        gridBagConstraints23.gridy = 0;
        gridBagConstraints23.fill = 3;
        jPanel18.add((Component)jPanel22, gridBagConstraints23);
        this.pbsUpdateBaseStatsCheckBox = jCheckBox122 = new JCheckBox();
        ((Component)jCheckBox122).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox122, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsUpdateBaseStatsCheckBox.text"));
        jCheckBox122.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsUpdateBaseStatsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints24 = new GridBagConstraints();
        gridBagConstraints24.gridx = 2;
        gridBagConstraints24.gridy = 4;
        gridBagConstraints24.anchor = 17;
        jPanel18.add((Component)jCheckBox122, gridBagConstraints24);
        this.pbsFollowMegaEvosCheckBox = jCheckBox121 = new JCheckBox();
        ((Component)jCheckBox121).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox121, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsFollowMegaEvosCheckBox.text"));
        jCheckBox121.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsFollowMegaEvosCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints25 = new GridBagConstraints();
        gridBagConstraints25.gridx = 2;
        gridBagConstraints25.gridy = 2;
        gridBagConstraints25.anchor = 17;
        jPanel18.add((Component)jCheckBox121, gridBagConstraints25);
        JComboBox jComboBox3 = new JComboBox();
        this.pbsUpdateComboBox = jComboBox3;
        ((Component)jComboBox3).setEnabled(false);
        DefaultComboBoxModel<String> defaultComboBoxModel = new DefaultComboBoxModel<String>();
        defaultComboBoxModel.addElement("--");
        jComboBox3.setModel(defaultComboBoxModel);
        GridBagConstraints gridBagConstraints26 = new GridBagConstraints();
        gridBagConstraints26.gridx = 3;
        gridBagConstraints26.gridy = 4;
        gridBagConstraints26.weightx = 0.6;
        gridBagConstraints26.anchor = 17;
        gridBagConstraints26.insets = new Insets(0, 5, 0, 0);
        jPanel18.add(jComboBox3, gridBagConstraints26);
        this.pbsEXPCurveComboBox = jComboBox2 = new JComboBox();
        ((Component)jComboBox2).setEnabled(false);
        DefaultComboBoxModel<String> defaultComboBoxModel2 = new DefaultComboBoxModel<String>();
        defaultComboBoxModel2.addElement("Medium Fast");
        jComboBox2.setModel(defaultComboBoxModel2);
        GridBagConstraints gridBagConstraints27 = new GridBagConstraints();
        gridBagConstraints27.gridx = 4;
        gridBagConstraints27.gridy = 2;
        gridBagConstraints27.anchor = 17;
        gridBagConstraints27.fill = 2;
        gridBagConstraints27.insets = new Insets(0, 20, 0, 5);
        jPanel18.add(jComboBox2, gridBagConstraints27);
        this.pbsAssignEvoStatsRandomlyCheckBox = jCheckBox120 = new JCheckBox();
        ((Component)jCheckBox120).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox120, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsAssignEvoStatsRandomlyCheckBox.text"));
        jCheckBox120.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsAssignEvoStatsRandomlyCheckBox.tooltipText"));
        GridBagConstraints gridBagConstraints28 = new GridBagConstraints();
        gridBagConstraints28.gridx = 2;
        gridBagConstraints28.gridy = 3;
        gridBagConstraints28.anchor = 17;
        jPanel18.add((Component)jCheckBox120, gridBagConstraints28);
        this.pbsRandomRadioButton = jRadioButton63 = new JRadioButton();
        ((Component)jRadioButton63).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton63, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsRandomRadioButton.text"));
        jRadioButton63.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsRandomRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints29 = new GridBagConstraints();
        gridBagConstraints29.gridx = 1;
        gridBagConstraints29.gridy = 3;
        gridBagConstraints29.anchor = 17;
        jPanel18.add((Component)jRadioButton63, gridBagConstraints29);
        this.pbsAllMediumFastRadioButton = jRadioButton62 = new JRadioButton();
        ((Component)jRadioButton62).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton62, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsAllMediumFastRadioButton.text"));
        jRadioButton62.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pbsAllMediumFastRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints30 = new GridBagConstraints();
        gridBagConstraints30.gridx = 5;
        gridBagConstraints30.gridy = 3;
        gridBagConstraints30.anchor = 17;
        jPanel18.add((Component)jRadioButton62, gridBagConstraints30);
        JPanel jPanel23 = new JPanel();
        GridBagConstraints gridBagConstraints31 = new GridBagConstraints();
        gridBagConstraints31.gridx = 3;
        gridBagConstraints31.gridy = 1;
        gridBagConstraints31.fill = 2;
        jPanel17.add((Component)jPanel23, gridBagConstraints31);
        JPanel jPanel24 = new JPanel();
        GridBagConstraints gridBagConstraints32 = new GridBagConstraints();
        gridBagConstraints32.gridx = 1;
        gridBagConstraints32.gridy = 4;
        gridBagConstraints32.weighty = 0.1;
        gridBagConstraints32.fill = 3;
        jPanel17.add((Component)jPanel24, gridBagConstraints32);
        JPanel jPanel25 = new JPanel();
        GridBagConstraints gridBagConstraints33 = new GridBagConstraints();
        gridBagConstraints33.gridx = 0;
        gridBagConstraints33.gridy = 1;
        gridBagConstraints33.fill = 2;
        jPanel17.add((Component)jPanel25, gridBagConstraints33);
        JPanel jPanel26 = new JPanel();
        jPanel26.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints34 = new GridBagConstraints();
        gridBagConstraints34.gridx = 1;
        gridBagConstraints34.gridy = 2;
        gridBagConstraints34.fill = 1;
        jPanel17.add((Component)jPanel26, gridBagConstraints34);
        jPanel26.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.ptPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel26.getFont()), null));
        this.ptUnchangedRadioButton = jRadioButton61 = new JRadioButton();
        ((Component)jRadioButton61).setEnabled(false);
        jRadioButton61.setHideActionText(false);
        this.$$$loadButtonText$$$(jRadioButton61, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.ptUnchangedRadioButton.text"));
        jRadioButton61.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.ptUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints35 = new GridBagConstraints();
        gridBagConstraints35.gridx = 1;
        gridBagConstraints35.gridy = 1;
        gridBagConstraints35.gridwidth = 2;
        gridBagConstraints35.weightx = 0.1;
        gridBagConstraints35.anchor = 17;
        jPanel26.add((Component)jRadioButton61, gridBagConstraints35);
        JPanel jPanel27 = new JPanel();
        GridBagConstraints gridBagConstraints36 = new GridBagConstraints();
        gridBagConstraints36.gridx = 3;
        gridBagConstraints36.gridy = 1;
        gridBagConstraints36.fill = 2;
        jPanel26.add((Component)jPanel27, gridBagConstraints36);
        JPanel jPanel28 = new JPanel();
        GridBagConstraints gridBagConstraints37 = new GridBagConstraints();
        gridBagConstraints37.gridx = 2;
        gridBagConstraints37.gridy = 5;
        gridBagConstraints37.fill = 3;
        jPanel26.add((Component)jPanel28, gridBagConstraints37);
        JPanel jPanel29 = new JPanel();
        GridBagConstraints gridBagConstraints38 = new GridBagConstraints();
        gridBagConstraints38.gridx = 0;
        gridBagConstraints38.gridy = 1;
        gridBagConstraints38.fill = 2;
        jPanel26.add((Component)jPanel29, gridBagConstraints38);
        JPanel jPanel30 = new JPanel();
        GridBagConstraints gridBagConstraints39 = new GridBagConstraints();
        gridBagConstraints39.gridx = 0;
        gridBagConstraints39.gridy = 0;
        gridBagConstraints39.fill = 3;
        jPanel26.add((Component)jPanel30, gridBagConstraints39);
        this.ptRandomFollowEvolutionsRadioButton = jRadioButton60 = new JRadioButton();
        ((Component)jRadioButton60).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton60, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.ptRandomFollowEvolutionsRadioButton.text"));
        jRadioButton60.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.ptRandomFollowEvolutionsRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints40 = new GridBagConstraints();
        gridBagConstraints40.gridx = 1;
        gridBagConstraints40.gridy = 2;
        gridBagConstraints40.gridwidth = 2;
        gridBagConstraints40.anchor = 17;
        jPanel26.add((Component)jRadioButton60, gridBagConstraints40);
        this.ptRandomCompletelyRadioButton = jRadioButton59 = new JRadioButton();
        ((Component)jRadioButton59).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton59, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.ptRandomCompletelyRadioButton.text"));
        jRadioButton59.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.ptRandomCompletelyRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints41 = new GridBagConstraints();
        gridBagConstraints41.gridx = 1;
        gridBagConstraints41.gridy = 3;
        gridBagConstraints41.gridwidth = 2;
        gridBagConstraints41.anchor = 17;
        jPanel26.add((Component)jRadioButton59, gridBagConstraints41);
        this.ptFollowMegaEvosCheckBox = jCheckBox119 = new JCheckBox();
        ((Component)jCheckBox119).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox119, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.ptFollowMegaEvosCheckBox.text"));
        jCheckBox119.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.ptFollowMegaEvosCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints42 = new GridBagConstraints();
        gridBagConstraints42.gridx = 1;
        gridBagConstraints42.gridy = 4;
        gridBagConstraints42.gridwidth = 2;
        gridBagConstraints42.anchor = 17;
        jPanel26.add((Component)jCheckBox119, gridBagConstraints42);
        this.ptIsDualTypeCheckBox = jCheckBox118 = new JCheckBox();
        ((Component)jCheckBox118).setEnabled(false);
        jCheckBox118.setSelected(false);
        this.$$$loadButtonText$$$(jCheckBox118, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.ptForceDualTypeCheckBox.text"));
        jCheckBox118.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.ptForceDualTypeCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints43 = new GridBagConstraints();
        gridBagConstraints43.gridx = 1;
        gridBagConstraints43.gridy = 5;
        gridBagConstraints43.anchor = 17;
        jPanel26.add((Component)jCheckBox118, gridBagConstraints43);
        this.pokemonAbilitiesPanel = jPanel11 = new JPanel();
        jPanel11.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints44 = new GridBagConstraints();
        gridBagConstraints44.gridx = 2;
        gridBagConstraints44.gridy = 2;
        gridBagConstraints44.weightx = 0.9;
        gridBagConstraints44.fill = 1;
        jPanel17.add((Component)jPanel11, gridBagConstraints44);
        jPanel11.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel11.getFont()), null));
        this.paUnchangedRadioButton = jRadioButton58 = new JRadioButton();
        ((Component)jRadioButton58).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton58, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paUnchangedRadioButton.text"));
        jRadioButton58.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints45 = new GridBagConstraints();
        gridBagConstraints45.gridx = 1;
        gridBagConstraints45.gridy = 1;
        gridBagConstraints45.anchor = 17;
        jPanel11.add((Component)jRadioButton58, gridBagConstraints45);
        JPanel jPanel31 = new JPanel();
        GridBagConstraints gridBagConstraints46 = new GridBagConstraints();
        gridBagConstraints46.gridx = 6;
        gridBagConstraints46.gridy = 1;
        gridBagConstraints46.weightx = 0.1;
        gridBagConstraints46.fill = 2;
        jPanel11.add((Component)jPanel31, gridBagConstraints46);
        JPanel jPanel32 = new JPanel();
        GridBagConstraints gridBagConstraints47 = new GridBagConstraints();
        gridBagConstraints47.gridx = 1;
        gridBagConstraints47.gridy = 4;
        gridBagConstraints47.weighty = 0.1;
        gridBagConstraints47.anchor = 13;
        gridBagConstraints47.fill = 3;
        jPanel11.add((Component)jPanel32, gridBagConstraints47);
        JPanel jPanel33 = new JPanel();
        GridBagConstraints gridBagConstraints48 = new GridBagConstraints();
        gridBagConstraints48.gridx = 0;
        gridBagConstraints48.gridy = 1;
        gridBagConstraints48.fill = 2;
        jPanel11.add((Component)jPanel33, gridBagConstraints48);
        JPanel jPanel34 = new JPanel();
        GridBagConstraints gridBagConstraints49 = new GridBagConstraints();
        gridBagConstraints49.gridx = 0;
        gridBagConstraints49.gridy = 0;
        gridBagConstraints49.fill = 3;
        jPanel11.add((Component)jPanel34, gridBagConstraints49);
        this.paRandomRadioButton = jRadioButton57 = new JRadioButton();
        ((Component)jRadioButton57).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton57, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paRandomRadioButton.text"));
        jRadioButton57.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paRandomRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints50 = new GridBagConstraints();
        gridBagConstraints50.gridx = 1;
        gridBagConstraints50.gridy = 2;
        gridBagConstraints50.anchor = 17;
        jPanel11.add((Component)jRadioButton57, gridBagConstraints50);
        this.paAllowWonderGuardCheckBox = jCheckBox117 = new JCheckBox();
        ((Component)jCheckBox117).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox117, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paAllowWonderGuardCheckBox.text"));
        jCheckBox117.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paAllowWonderGuardCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints51 = new GridBagConstraints();
        gridBagConstraints51.gridx = 2;
        gridBagConstraints51.gridy = 1;
        gridBagConstraints51.anchor = 17;
        gridBagConstraints51.insets = new Insets(0, 5, 0, 0);
        jPanel11.add((Component)jCheckBox117, gridBagConstraints51);
        this.paFollowEvolutionsCheckBox = jCheckBox116 = new JCheckBox();
        ((Component)jCheckBox116).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox116, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paFollowEvolutionsCheckBox.text"));
        jCheckBox116.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paFollowEvolutionsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints52 = new GridBagConstraints();
        gridBagConstraints52.gridx = 2;
        gridBagConstraints52.gridy = 2;
        gridBagConstraints52.anchor = 17;
        gridBagConstraints52.insets = new Insets(0, 5, 0, 0);
        jPanel11.add((Component)jCheckBox116, gridBagConstraints52);
        JLabel jLabel12 = new JLabel();
        this.$$$loadLabelText$$$(jLabel12, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paBanLabel.text"));
        GridBagConstraints gridBagConstraints53 = new GridBagConstraints();
        gridBagConstraints53.gridx = 1;
        gridBagConstraints53.gridy = 3;
        gridBagConstraints53.anchor = 13;
        gridBagConstraints53.insets = new Insets(5, 0, 0, 0);
        jPanel11.add((Component)jLabel12, gridBagConstraints53);
        this.paTrappingAbilitiesCheckBox = jCheckBox115 = new JCheckBox();
        ((Component)jCheckBox115).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox115, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paTrappingAbilitiesCheckBox.text"));
        jCheckBox115.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paTrappingAbilitiesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints54 = new GridBagConstraints();
        gridBagConstraints54.gridx = 2;
        gridBagConstraints54.gridy = 3;
        gridBagConstraints54.anchor = 17;
        gridBagConstraints54.insets = new Insets(0, 5, 0, 0);
        jPanel11.add((Component)jCheckBox115, gridBagConstraints54);
        this.paNegativeAbilitiesCheckBox = jCheckBox114 = new JCheckBox();
        ((Component)jCheckBox114).setEnabled(false);
        jCheckBox114.setSelected(false);
        this.$$$loadButtonText$$$(jCheckBox114, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paNegativeAbilitiesCheckBox.text"));
        jCheckBox114.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paNegativeAbilitiesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints55 = new GridBagConstraints();
        gridBagConstraints55.gridx = 3;
        gridBagConstraints55.gridy = 3;
        gridBagConstraints55.anchor = 17;
        jPanel11.add((Component)jCheckBox114, gridBagConstraints55);
        this.paBadAbilitiesCheckBox = jCheckBox113 = new JCheckBox();
        ((Component)jCheckBox113).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox113, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paBadAbilitiesCheckBox.text"));
        jCheckBox113.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paBadAbilitiesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints56 = new GridBagConstraints();
        gridBagConstraints56.gridx = 4;
        gridBagConstraints56.gridy = 3;
        gridBagConstraints56.gridwidth = 2;
        gridBagConstraints56.anchor = 17;
        jPanel11.add((Component)jCheckBox113, gridBagConstraints56);
        this.paWeighDuplicatesTogetherCheckBox = jCheckBox112 = new JCheckBox();
        ((Component)jCheckBox112).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox112, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paWeighDuplicatesTogetherCheckBox.text"));
        jCheckBox112.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paWeighDuplicatesTogetherCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints57 = new GridBagConstraints();
        gridBagConstraints57.gridx = 3;
        gridBagConstraints57.gridy = 1;
        gridBagConstraints57.gridwidth = 2;
        gridBagConstraints57.anchor = 17;
        jPanel11.add((Component)jCheckBox112, gridBagConstraints57);
        this.paEnsureTwoAbilitiesCheckbox = jCheckBox111 = new JCheckBox();
        ((Component)jCheckBox111).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox111, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paEnsureTwoAbilitiesCheckbox.text"));
        jCheckBox111.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paEnsureTwoAbilitiesCheckbox.toolTipText"));
        GridBagConstraints gridBagConstraints58 = new GridBagConstraints();
        gridBagConstraints58.gridx = 5;
        gridBagConstraints58.gridy = 1;
        gridBagConstraints58.anchor = 17;
        jPanel11.add((Component)jCheckBox111, gridBagConstraints58);
        this.paFollowMegaEvosCheckBox = jCheckBox110 = new JCheckBox();
        ((Component)jCheckBox110).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox110, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paFollowMegaEvosCheckBox.text"));
        jCheckBox110.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.paFollowMegaEvosCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints59 = new GridBagConstraints();
        gridBagConstraints59.gridx = 3;
        gridBagConstraints59.gridy = 2;
        gridBagConstraints59.gridwidth = 2;
        gridBagConstraints59.anchor = 17;
        jPanel11.add((Component)jCheckBox110, gridBagConstraints59);
        JPanel jPanel35 = new JPanel();
        jPanel35.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints60 = new GridBagConstraints();
        gridBagConstraints60.gridx = 1;
        gridBagConstraints60.gridy = 3;
        gridBagConstraints60.gridwidth = 2;
        gridBagConstraints60.fill = 1;
        jPanel17.add((Component)jPanel35, gridBagConstraints60);
        jPanel35.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pePanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel35.getFont()), null));
        this.peUnchangedRadioButton = jRadioButton56 = new JRadioButton();
        ((Component)jRadioButton56).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton56, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peUnchangedRadioButton.text"));
        jRadioButton56.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints61 = new GridBagConstraints();
        gridBagConstraints61.gridx = 1;
        gridBagConstraints61.gridy = 1;
        gridBagConstraints61.weightx = 0.1;
        gridBagConstraints61.anchor = 17;
        jPanel35.add((Component)jRadioButton56, gridBagConstraints61);
        JPanel jPanel36 = new JPanel();
        GridBagConstraints gridBagConstraints62 = new GridBagConstraints();
        gridBagConstraints62.gridx = 4;
        gridBagConstraints62.gridy = 1;
        gridBagConstraints62.fill = 2;
        jPanel35.add((Component)jPanel36, gridBagConstraints62);
        JPanel jPanel37 = new JPanel();
        GridBagConstraints gridBagConstraints63 = new GridBagConstraints();
        gridBagConstraints63.gridx = 1;
        gridBagConstraints63.gridy = 6;
        gridBagConstraints63.fill = 3;
        jPanel35.add((Component)jPanel37, gridBagConstraints63);
        JPanel jPanel38 = new JPanel();
        GridBagConstraints gridBagConstraints64 = new GridBagConstraints();
        gridBagConstraints64.gridx = 0;
        gridBagConstraints64.gridy = 1;
        gridBagConstraints64.fill = 2;
        jPanel35.add((Component)jPanel38, gridBagConstraints64);
        JPanel jPanel39 = new JPanel();
        GridBagConstraints gridBagConstraints65 = new GridBagConstraints();
        gridBagConstraints65.gridx = 0;
        gridBagConstraints65.gridy = 0;
        gridBagConstraints65.fill = 3;
        jPanel35.add((Component)jPanel39, gridBagConstraints65);
        this.peRandomRadioButton = jRadioButton55 = new JRadioButton();
        ((Component)jRadioButton55).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton55, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peRandomRadioButton.text"));
        jRadioButton55.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peRandomRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints66 = new GridBagConstraints();
        gridBagConstraints66.gridx = 1;
        gridBagConstraints66.gridy = 2;
        gridBagConstraints66.anchor = 17;
        jPanel35.add((Component)jRadioButton55, gridBagConstraints66);
        this.peSimilarStrengthCheckBox = jCheckBox109 = new JCheckBox();
        ((Component)jCheckBox109).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox109, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peSimilarStrengthCheckBox.text"));
        jCheckBox109.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peSimilarStrengthCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints67 = new GridBagConstraints();
        gridBagConstraints67.gridx = 2;
        gridBagConstraints67.gridy = 1;
        gridBagConstraints67.weightx = 0.9;
        gridBagConstraints67.anchor = 17;
        jPanel35.add((Component)jCheckBox109, gridBagConstraints67);
        this.peSameTypingCheckBox = jCheckBox108 = new JCheckBox();
        ((Component)jCheckBox108).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox108, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peSameTypingCheckBox.text"));
        jCheckBox108.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peSameTypingCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints68 = new GridBagConstraints();
        gridBagConstraints68.gridx = 2;
        gridBagConstraints68.gridy = 2;
        gridBagConstraints68.anchor = 17;
        jPanel35.add((Component)jCheckBox108, gridBagConstraints68);
        this.peLimitEvolutionsToThreeCheckBox = jCheckBox107 = new JCheckBox();
        ((Component)jCheckBox107).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox107, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peLimitEvolutionsToThreeCheckBox.text"));
        jCheckBox107.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peLimitEvolutionsToThreeCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints69 = new GridBagConstraints();
        gridBagConstraints69.gridx = 2;
        gridBagConstraints69.gridy = 3;
        gridBagConstraints69.anchor = 17;
        jPanel35.add((Component)jCheckBox107, gridBagConstraints69);
        this.peForceChangeCheckBox = jCheckBox106 = new JCheckBox();
        ((Component)jCheckBox106).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox106, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peForceChangeCheckBox.text"));
        jCheckBox106.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peForceChangeCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints70 = new GridBagConstraints();
        gridBagConstraints70.gridx = 2;
        gridBagConstraints70.gridy = 4;
        gridBagConstraints70.anchor = 17;
        jPanel35.add((Component)jCheckBox106, gridBagConstraints70);
        this.peChangeImpossibleEvosCheckBox = jCheckBox105 = new JCheckBox();
        ((Component)jCheckBox105).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox105, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peChangeImpossibleEvosCheckBox.text"));
        jCheckBox105.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peChangeImpossibleEvosCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints71 = new GridBagConstraints();
        gridBagConstraints71.gridx = 3;
        gridBagConstraints71.gridy = 1;
        gridBagConstraints71.anchor = 17;
        jPanel35.add((Component)jCheckBox105, gridBagConstraints71);
        this.peMakeEvolutionsEasierCheckBox = jCheckBox104 = new JCheckBox();
        ((Component)jCheckBox104).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox104, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peMakeEvolutionsEasierCheckBox.text"));
        jCheckBox104.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peMakeEvolutionsEasierCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints72 = new GridBagConstraints();
        gridBagConstraints72.gridx = 3;
        gridBagConstraints72.gridy = 2;
        gridBagConstraints72.anchor = 17;
        jPanel35.add((Component)jCheckBox104, gridBagConstraints72);
        this.peAllowAltFormesCheckBox = jCheckBox103 = new JCheckBox();
        ((Component)jCheckBox103).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox103, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peAllowAltFormesCheckBox.text"));
        jCheckBox103.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peAllowAltFormesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints73 = new GridBagConstraints();
        gridBagConstraints73.gridx = 2;
        gridBagConstraints73.gridy = 5;
        gridBagConstraints73.anchor = 17;
        jPanel35.add((Component)jCheckBox103, gridBagConstraints73);
        this.peRemoveTimeBasedEvolutionsCheckBox = jCheckBox102 = new JCheckBox();
        ((Component)jCheckBox102).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox102, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peRemoveTimeBasedEvolutions.text"));
        jCheckBox102.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peRemoveTimeBasedEvolutions.toolTipText"));
        GridBagConstraints gridBagConstraints74 = new GridBagConstraints();
        gridBagConstraints74.gridx = 3;
        gridBagConstraints74.gridy = 3;
        gridBagConstraints74.anchor = 17;
        jPanel35.add((Component)jCheckBox102, gridBagConstraints74);
        this.peRandomEveryLevelRadioButton = jRadioButton54 = new JRadioButton();
        ((Component)jRadioButton54).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton54, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peRandomEveryLevelRadioButton.text"));
        jRadioButton54.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.peRandomEveryLevelRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints75 = new GridBagConstraints();
        gridBagConstraints75.gridx = 1;
        gridBagConstraints75.gridy = 3;
        gridBagConstraints75.anchor = 17;
        jPanel35.add((Component)jRadioButton54, gridBagConstraints75);
        JPanel jPanel40 = new JPanel();
        GridBagConstraints gridBagConstraints76 = new GridBagConstraints();
        gridBagConstraints76.gridx = 0;
        gridBagConstraints76.gridy = 0;
        gridBagConstraints76.fill = 3;
        jPanel17.add((Component)jPanel40, gridBagConstraints76);
        JPanel jPanel41 = new JPanel();
        jPanel41.setLayout(new GridBagLayout());
        jTabbedPane.addTab(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.startersStaticsTradesPanel"), null, jPanel41, null);
        JPanel jPanel42 = new JPanel();
        jPanel42.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints77 = new GridBagConstraints();
        gridBagConstraints77.gridx = 1;
        gridBagConstraints77.gridy = 1;
        gridBagConstraints77.weightx = 0.1;
        gridBagConstraints77.weighty = 0.1;
        gridBagConstraints77.fill = 1;
        jPanel41.add((Component)jPanel42, gridBagConstraints77);
        jPanel42.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel42.getFont()), null));
        this.spUnchangedRadioButton = jRadioButton53 = new JRadioButton();
        ((Component)jRadioButton53).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton53, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spUnchangedRadioButton.text"));
        jRadioButton53.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints78 = new GridBagConstraints();
        gridBagConstraints78.gridx = 1;
        gridBagConstraints78.gridy = 1;
        gridBagConstraints78.anchor = 17;
        jPanel42.add((Component)jRadioButton53, gridBagConstraints78);
        JPanel jPanel43 = new JPanel();
        GridBagConstraints gridBagConstraints79 = new GridBagConstraints();
        gridBagConstraints79.gridx = 6;
        gridBagConstraints79.gridy = 1;
        gridBagConstraints79.weightx = 0.1;
        gridBagConstraints79.fill = 2;
        jPanel42.add((Component)jPanel43, gridBagConstraints79);
        JPanel jPanel44 = new JPanel();
        GridBagConstraints gridBagConstraints80 = new GridBagConstraints();
        gridBagConstraints80.gridx = 1;
        gridBagConstraints80.gridy = 9;
        gridBagConstraints80.gridwidth = 2;
        gridBagConstraints80.fill = 3;
        jPanel42.add((Component)jPanel44, gridBagConstraints80);
        JPanel jPanel45 = new JPanel();
        GridBagConstraints gridBagConstraints81 = new GridBagConstraints();
        gridBagConstraints81.gridx = 0;
        gridBagConstraints81.gridy = 1;
        gridBagConstraints81.fill = 2;
        jPanel42.add((Component)jPanel45, gridBagConstraints81);
        JPanel jPanel46 = new JPanel();
        GridBagConstraints gridBagConstraints82 = new GridBagConstraints();
        gridBagConstraints82.gridx = 0;
        gridBagConstraints82.gridy = 0;
        gridBagConstraints82.fill = 3;
        jPanel42.add((Component)jPanel46, gridBagConstraints82);
        this.spCustomRadioButton = jRadioButton52 = new JRadioButton();
        ((Component)jRadioButton52).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton52, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spCustomRadioButton.text"));
        jRadioButton52.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spCustomRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints83 = new GridBagConstraints();
        gridBagConstraints83.gridx = 1;
        gridBagConstraints83.gridy = 2;
        gridBagConstraints83.anchor = 17;
        jPanel42.add((Component)jRadioButton52, gridBagConstraints83);
        this.spRandomCompletelyRadioButton = jRadioButton51 = new JRadioButton();
        ((Component)jRadioButton51).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton51, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spRandomCompletelyRadioButton.text"));
        jRadioButton51.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spRandomCompletelyRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints84 = new GridBagConstraints();
        gridBagConstraints84.gridx = 1;
        gridBagConstraints84.gridy = 3;
        gridBagConstraints84.gridwidth = 2;
        gridBagConstraints84.anchor = 17;
        jPanel42.add((Component)jRadioButton51, gridBagConstraints84);
        this.spRandomTwoEvosRadioButton = jRadioButton50 = new JRadioButton();
        ((Component)jRadioButton50).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton50, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spRandomTwoEvosRadioButton.text"));
        jRadioButton50.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spRandomTwoEvosRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints85 = new GridBagConstraints();
        gridBagConstraints85.gridx = 1;
        gridBagConstraints85.gridy = 4;
        gridBagConstraints85.gridwidth = 4;
        gridBagConstraints85.anchor = 17;
        jPanel42.add((Component)jRadioButton50, gridBagConstraints85);
        JComboBox jComboBox4 = new JComboBox();
        this.spComboBox1 = jComboBox4;
        ((Component)jComboBox4).setEnabled(false);
        DefaultComboBoxModel<String> defaultComboBoxModel3 = new DefaultComboBoxModel<String>();
        defaultComboBoxModel3.addElement("--");
        jComboBox4.setModel(defaultComboBoxModel3);
        GridBagConstraints gridBagConstraints86 = new GridBagConstraints();
        gridBagConstraints86.gridx = 2;
        gridBagConstraints86.gridy = 2;
        gridBagConstraints86.anchor = 17;
        jPanel42.add(jComboBox4, gridBagConstraints86);
        JComboBox jComboBox5 = new JComboBox();
        this.spComboBox2 = jComboBox5;
        ((Component)jComboBox5).setEnabled(false);
        DefaultComboBoxModel<String> defaultComboBoxModel4 = new DefaultComboBoxModel<String>();
        defaultComboBoxModel4.addElement("--");
        jComboBox5.setModel(defaultComboBoxModel4);
        GridBagConstraints gridBagConstraints87 = new GridBagConstraints();
        gridBagConstraints87.gridx = 3;
        gridBagConstraints87.gridy = 2;
        gridBagConstraints87.anchor = 17;
        gridBagConstraints87.insets = new Insets(0, 5, 0, 0);
        jPanel42.add(jComboBox5, gridBagConstraints87);
        JComboBox jComboBox6 = new JComboBox();
        this.spComboBox3 = jComboBox6;
        ((Component)jComboBox6).setEnabled(false);
        DefaultComboBoxModel<String> defaultComboBoxModel5 = new DefaultComboBoxModel<String>();
        defaultComboBoxModel5.addElement("--");
        jComboBox6.setModel(defaultComboBoxModel5);
        GridBagConstraints gridBagConstraints88 = new GridBagConstraints();
        gridBagConstraints88.gridx = 4;
        gridBagConstraints88.gridy = 2;
        gridBagConstraints88.anchor = 17;
        gridBagConstraints88.insets = new Insets(0, 5, 0, 5);
        jPanel42.add(jComboBox6, gridBagConstraints88);

        this.spCustomSetAllRandomButton = new JButton();
        this.spCustomSetAllRandomButton.setEnabled(false);
        this.$$$loadButtonText$$$(this.spCustomSetAllRandomButton, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spCustomSetAllRandomButton.text"));
        this.spCustomSetAllRandomButton.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spCustomSetAllRandomButton.toolTipText"));
        GridBagConstraints gbcSpSetAllRand = new GridBagConstraints();
        gbcSpSetAllRand.gridx = 3;
        gbcSpSetAllRand.gridy = 3;
        gbcSpSetAllRand.gridwidth = 2;
        gbcSpSetAllRand.anchor = 17;
        gbcSpSetAllRand.insets = new Insets(2, 5, 2, 5);
        jPanel42.add(this.spCustomSetAllRandomButton, gbcSpSetAllRand);
        this.spRandomizeStarterHeldItemsCheckBox = jCheckBox101 = new JCheckBox();
        ((Component)jCheckBox101).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox101, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spRandomizeStarterHeldItemsCheckBox.text"));
        jCheckBox101.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spRandomizeStarterHeldItemsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints89 = new GridBagConstraints();
        gridBagConstraints89.gridx = 5;
        gridBagConstraints89.gridy = 2;
        gridBagConstraints89.anchor = 17;
        jPanel42.add((Component)jCheckBox101, gridBagConstraints89);
        this.spBanBadItemsCheckBox = jCheckBox100 = new JCheckBox();
        ((Component)jCheckBox100).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox100, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spBanBadItemsCheckBox.text"));
        jCheckBox100.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spBanBadItemsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints90 = new GridBagConstraints();
        gridBagConstraints90.gridx = 5;
        gridBagConstraints90.gridy = 3;
        gridBagConstraints90.anchor = 17;
        jPanel42.add((Component)jCheckBox100, gridBagConstraints90);
        this.spAllowAltFormesCheckBox = jCheckBox99 = new JCheckBox();
        ((Component)jCheckBox99).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox99, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spAllowAltFormesCheckBox.text"));
        jCheckBox99.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spAllowAltFormesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints91 = new GridBagConstraints();
        gridBagConstraints91.gridx = 5;
        gridBagConstraints91.gridy = 4;
        gridBagConstraints91.anchor = 17;
        jPanel42.add((Component)jCheckBox99, gridBagConstraints91);

        this.spSameTypeBaseRadioButton = new JRadioButton();
        this.spSameTypeBaseRadioButton.setEnabled(false);
        this.$$$loadButtonText$$$(this.spSameTypeBaseRadioButton, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spSameTypeBaseRadioButton.text"));
        this.spSameTypeBaseRadioButton.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spSameTypeBaseRadioButton.toolTipText"));
        GridBagConstraints gbcSpSameType = new GridBagConstraints();
        gbcSpSameType.gridx = 1;
        gbcSpSameType.gridy = 5;
        gbcSpSameType.gridwidth = 2;
        gbcSpSameType.anchor = 17;
        jPanel42.add(this.spSameTypeBaseRadioButton, gbcSpSameType);

        this.spSameTypeComboBox = new JComboBox<>();
        this.spSameTypeComboBox.setEnabled(false);
        this.spSameTypeComboBox.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spSameTypeComboBox.toolTipText"));
        GridBagConstraints gbcSpSameTypeCb = new GridBagConstraints();
        gbcSpSameTypeCb.gridx = 3;
        gbcSpSameTypeCb.gridy = 5;
        gbcSpSameTypeCb.gridwidth = 2;
        gbcSpSameTypeCb.anchor = 17;
        gbcSpSameTypeCb.insets = new Insets(0, 5, 0, 5);
        jPanel42.add(this.spSameTypeComboBox, gbcSpSameTypeCb);

        this.spTriangleRadioButton = new JRadioButton();
        this.spTriangleRadioButton.setEnabled(false);
        this.$$$loadButtonText$$$(this.spTriangleRadioButton, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spTriangleRadioButton.text"));
        this.spTriangleRadioButton.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spTriangleRadioButton.toolTipText"));
        GridBagConstraints gbcSpTriangle = new GridBagConstraints();
        gbcSpTriangle.gridx = 1;
        gbcSpTriangle.gridy = 6;
        gbcSpTriangle.gridwidth = 4;
        gbcSpTriangle.anchor = 17;
        jPanel42.add(this.spTriangleRadioButton, gbcSpTriangle);

        this.spNoEvoRadioButton = new JRadioButton();
        this.spNoEvoRadioButton.setEnabled(false);
        this.$$$loadButtonText$$$(this.spNoEvoRadioButton, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spNoEvoRadioButton.text"));
        this.spNoEvoRadioButton.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spNoEvoRadioButton.toolTipText"));
        GridBagConstraints gbcSpNoEvo = new GridBagConstraints();
        gbcSpNoEvo.gridx = 1;
        gbcSpNoEvo.gridy = 7;
        gbcSpNoEvo.gridwidth = 4;
        gbcSpNoEvo.anchor = 17;
        jPanel42.add(this.spNoEvoRadioButton, gbcSpNoEvo);

        this.spFilterPanel = new JPanel(new GridBagLayout());
        this.spFilterPanel.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.spFilterPanel.title"), 0, 0, null, null));
        String[] slotKeys = new String[] { "GUI.spFilterSlot1Label.text", "GUI.spFilterSlot2Label.text", "GUI.spFilterSlot3Label.text" };
        for (int i = 0; i < 3; i++) {
            JLabel lbl = new JLabel();
            lbl.setEnabled(false);
            this.$$$loadLabelText$$$(lbl, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString(slotKeys[i]));
            this.spFilterSlotLabels[i] = lbl;
            GridBagConstraints gLbl = new GridBagConstraints();
            gLbl.gridx = 0;
            gLbl.gridy = i;
            gLbl.anchor = 17;
            gLbl.insets = new Insets(2, 4, 2, 6);
            this.spFilterPanel.add(lbl, gLbl);

            JComboBox<ComboOption> typeCb = new JComboBox<>();
            typeCb.setEnabled(false);
            this.spFilterTypeCombos[i] = typeCb;
            GridBagConstraints gType = new GridBagConstraints();
            gType.gridx = 1;
            gType.gridy = i;
            gType.anchor = 17;
            gType.insets = new Insets(2, 0, 2, 6);
            this.spFilterPanel.add(typeCb, gType);

            JComboBox<ComboOption> genCb = new JComboBox<>();
            genCb.setEnabled(false);
            this.spFilterGenCombos[i] = genCb;
            GridBagConstraints gGen = new GridBagConstraints();
            gGen.gridx = 2;
            gGen.gridy = i;
            gGen.anchor = 17;
            gGen.insets = new Insets(2, 0, 2, 6);
            this.spFilterPanel.add(genCb, gGen);

            JComboBox<ComboOption> evoCb = new JComboBox<>();
            evoCb.setEnabled(false);
            this.spFilterEvoCombos[i] = evoCb;
            GridBagConstraints gEvo = new GridBagConstraints();
            gEvo.gridx = 3;
            gEvo.gridy = i;
            gEvo.anchor = 17;
            gEvo.weightx = 1.0;
            gEvo.insets = new Insets(2, 0, 2, 4);
            this.spFilterPanel.add(evoCb, gEvo);
        }
        GridBagConstraints gbcSpFilterPanel = new GridBagConstraints();
        gbcSpFilterPanel.gridx = 1;
        gbcSpFilterPanel.gridy = 8;
        gbcSpFilterPanel.gridwidth = 5;
        gbcSpFilterPanel.fill = 2;
        gbcSpFilterPanel.insets = new Insets(6, 0, 2, 0);
        jPanel42.add(this.spFilterPanel, gbcSpFilterPanel);
        JPanel jPanel47 = new JPanel();
        GridBagConstraints gridBagConstraints92 = new GridBagConstraints();
        gridBagConstraints92.gridx = 2;
        gridBagConstraints92.gridy = 1;
        gridBagConstraints92.fill = 2;
        jPanel41.add((Component)jPanel47, gridBagConstraints92);
        JPanel jPanel48 = new JPanel();
        GridBagConstraints gridBagConstraints93 = new GridBagConstraints();
        gridBagConstraints93.gridx = 1;
        gridBagConstraints93.gridy = 4;
        gridBagConstraints93.fill = 3;
        jPanel41.add((Component)jPanel48, gridBagConstraints93);
        JPanel jPanel49 = new JPanel();
        GridBagConstraints gridBagConstraints94 = new GridBagConstraints();
        gridBagConstraints94.gridx = 0;
        gridBagConstraints94.gridy = 1;
        gridBagConstraints94.fill = 2;
        jPanel41.add((Component)jPanel49, gridBagConstraints94);
        JPanel jPanel50 = new JPanel();
        GridBagConstraints gridBagConstraints95 = new GridBagConstraints();
        gridBagConstraints95.gridx = 1;
        gridBagConstraints95.gridy = 0;
        gridBagConstraints95.fill = 3;
        jPanel41.add((Component)jPanel50, gridBagConstraints95);
        JPanel jPanel51 = new JPanel();
        jPanel51.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints96 = new GridBagConstraints();
        gridBagConstraints96.gridx = 1;
        gridBagConstraints96.gridy = 2;
        gridBagConstraints96.weighty = 0.1;
        gridBagConstraints96.fill = 1;
        jPanel41.add((Component)jPanel51, gridBagConstraints96);
        jPanel51.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel51.getFont()), null));
        this.stpUnchangedRadioButton = jRadioButton49 = new JRadioButton();
        ((Component)jRadioButton49).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton49, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpUnchangedRadioButton.text"));
        jRadioButton49.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints97 = new GridBagConstraints();
        gridBagConstraints97.gridx = 1;
        gridBagConstraints97.gridy = 1;
        gridBagConstraints97.weightx = 0.1;
        gridBagConstraints97.anchor = 17;
        jPanel51.add((Component)jRadioButton49, gridBagConstraints97);
        JPanel jPanel52 = new JPanel();
        GridBagConstraints gridBagConstraints98 = new GridBagConstraints();
        gridBagConstraints98.gridx = 5;
        gridBagConstraints98.gridy = 1;
        gridBagConstraints98.weightx = 6.0;
        gridBagConstraints98.fill = 2;
        jPanel51.add((Component)jPanel52, gridBagConstraints98);
        JPanel jPanel53 = new JPanel();
        GridBagConstraints gridBagConstraints99 = new GridBagConstraints();
        gridBagConstraints99.gridx = 1;
        gridBagConstraints99.gridy = 6;
        gridBagConstraints99.gridwidth = 4;
        gridBagConstraints99.fill = 3;
        jPanel51.add((Component)jPanel53, gridBagConstraints99);
        JPanel jPanel54 = new JPanel();
        GridBagConstraints gridBagConstraints100 = new GridBagConstraints();
        gridBagConstraints100.gridx = 0;
        gridBagConstraints100.gridy = 1;
        gridBagConstraints100.fill = 2;
        jPanel51.add((Component)jPanel54, gridBagConstraints100);
        JPanel jPanel55 = new JPanel();
        GridBagConstraints gridBagConstraints101 = new GridBagConstraints();
        gridBagConstraints101.gridx = 0;
        gridBagConstraints101.gridy = 0;
        gridBagConstraints101.fill = 3;
        jPanel51.add((Component)jPanel55, gridBagConstraints101);
        this.stpSwapLegendariesSwapStandardsRadioButton = jRadioButton48 = new JRadioButton();
        ((Component)jRadioButton48).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton48, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpSwapLegendariesSwapStandardsRadioButton.text"));
        jRadioButton48.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpSwapLegendariesSwapStandardsRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints102 = new GridBagConstraints();
        gridBagConstraints102.gridx = 1;
        gridBagConstraints102.gridy = 2;
        gridBagConstraints102.anchor = 17;
        jPanel51.add((Component)jRadioButton48, gridBagConstraints102);
        this.stpRandomCompletelyRadioButton = jRadioButton47 = new JRadioButton();
        ((Component)jRadioButton47).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton47, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpRandomCompletelyRadioButton.text"));
        jRadioButton47.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpRandomCompletelyRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints103 = new GridBagConstraints();
        gridBagConstraints103.gridx = 1;
        gridBagConstraints103.gridy = 3;
        gridBagConstraints103.anchor = 17;
        jPanel51.add((Component)jRadioButton47, gridBagConstraints103);
        this.stpRandomSimilarStrengthRadioButton = jRadioButton46 = new JRadioButton();
        ((Component)jRadioButton46).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton46, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpRandomSimilarStrengthRadioButton.text"));
        jRadioButton46.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpRandomSimilarStrengthRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints104 = new GridBagConstraints();
        gridBagConstraints104.gridx = 1;
        gridBagConstraints104.gridy = 4;
        gridBagConstraints104.anchor = 17;
        jPanel51.add((Component)jRadioButton46, gridBagConstraints104);
        this.stpSwapMegaEvosCheckBox = jCheckBox98 = new JCheckBox();
        ((Component)jCheckBox98).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox98, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpSwapMegaEvosCheckBox.text"));
        jCheckBox98.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpSwapMegaEvosCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints105 = new GridBagConstraints();
        gridBagConstraints105.gridx = 2;
        gridBagConstraints105.gridy = 4;
        gridBagConstraints105.anchor = 17;
        jPanel51.add((Component)jCheckBox98, gridBagConstraints105);
        this.stpPercentageLevelModifierCheckBox = jCheckBox97 = new JCheckBox();
        ((Component)jCheckBox97).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox97, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpPercentageLevelModifierCheckBox.text"));
        jCheckBox97.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpPercentageLevelModifierCheckBox.tooltipText"));
        GridBagConstraints gridBagConstraints106 = new GridBagConstraints();
        gridBagConstraints106.gridx = 4;
        gridBagConstraints106.gridy = 1;
        gridBagConstraints106.weightx = 6.0;
        gridBagConstraints106.anchor = 17;
        jPanel51.add((Component)jCheckBox97, gridBagConstraints106);
        this.stpPercentageLevelModifierSlider = jSlider10 = new JSlider();
        ((Component)jSlider10).setEnabled(false);
        jSlider10.setMajorTickSpacing(10);
        jSlider10.setMaximum(50);
        jSlider10.setMinimum(-50);
        jSlider10.setMinorTickSpacing(2);
        jSlider10.setPaintLabels(true);
        jSlider10.setPaintTicks(true);
        jSlider10.setSnapToTicks(true);
        jSlider10.setValue(0);
        GridBagConstraints gridBagConstraints107 = new GridBagConstraints();
        gridBagConstraints107.gridx = 4;
        gridBagConstraints107.gridy = 2;
        gridBagConstraints107.gridheight = 3;
        gridBagConstraints107.anchor = 17;
        gridBagConstraints107.fill = 2;
        jPanel51.add((Component)jSlider10, gridBagConstraints107);
        this.stpRandomize600BSTCheckBox = jCheckBox96 = new JCheckBox();
        ((Component)jCheckBox96).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox96, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpRandomize600BSTCheckBox.text"));
        jCheckBox96.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpRandomize600BSTCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints108 = new GridBagConstraints();
        gridBagConstraints108.gridx = 2;
        gridBagConstraints108.gridy = 1;
        gridBagConstraints108.weightx = 0.8;
        gridBagConstraints108.anchor = 17;
        jPanel51.add((Component)jCheckBox96, gridBagConstraints108);
        this.stpAllowAltFormesCheckBox = jCheckBox95 = new JCheckBox();
        ((Component)jCheckBox95).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox95, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpAllowAltFormesCheckBox.text"));
        jCheckBox95.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpAllowAltFormesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints109 = new GridBagConstraints();
        gridBagConstraints109.gridx = 2;
        gridBagConstraints109.gridy = 3;
        gridBagConstraints109.anchor = 17;
        jPanel51.add((Component)jCheckBox95, gridBagConstraints109);
        this.stpLimitMainGameLegendariesCheckBox = jCheckBox94 = new JCheckBox();
        ((Component)jCheckBox94).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox94, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpLimitMainGameLegendariesCheckBox.text"));
        jCheckBox94.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpLimitMainGameLegendariesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints110 = new GridBagConstraints();
        gridBagConstraints110.gridx = 2;
        gridBagConstraints110.gridy = 2;
        gridBagConstraints110.weightx = 1.0;
        gridBagConstraints110.anchor = 17;
        jPanel51.add((Component)jCheckBox94, gridBagConstraints110);
        this.stpFixMusicCheckBox = jCheckBox93 = new JCheckBox();
        ((Component)jCheckBox93).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox93, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpFixMusicAllCheckBox.text"));
        jCheckBox93.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.stpFixMusicAllCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints111 = new GridBagConstraints();
        gridBagConstraints111.gridx = 2;
        gridBagConstraints111.gridy = 5;
        gridBagConstraints111.anchor = 17;
        jPanel51.add((Component)jCheckBox93, gridBagConstraints111);
        JPanel jPanel56 = new JPanel();
        jPanel56.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints112 = new GridBagConstraints();
        gridBagConstraints112.gridx = 1;
        gridBagConstraints112.gridy = 3;
        gridBagConstraints112.weighty = 0.1;
        gridBagConstraints112.fill = 1;
        jPanel41.add((Component)jPanel56, gridBagConstraints112);
        jPanel56.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.igtPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel56.getFont()), null));
        this.igtUnchangedRadioButton = jRadioButton45 = new JRadioButton();
        ((Component)jRadioButton45).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton45, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.igtUnchangedRadioButton.text"));
        jRadioButton45.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.igtUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints113 = new GridBagConstraints();
        gridBagConstraints113.gridx = 1;
        gridBagConstraints113.gridy = 1;
        gridBagConstraints113.weightx = 0.1;
        gridBagConstraints113.anchor = 17;
        jPanel56.add((Component)jRadioButton45, gridBagConstraints113);
        JPanel jPanel57 = new JPanel();
        GridBagConstraints gridBagConstraints114 = new GridBagConstraints();
        gridBagConstraints114.gridx = 3;
        gridBagConstraints114.gridy = 1;
        gridBagConstraints114.fill = 2;
        jPanel56.add((Component)jPanel57, gridBagConstraints114);
        JPanel jPanel58 = new JPanel();
        GridBagConstraints gridBagConstraints115 = new GridBagConstraints();
        gridBagConstraints115.gridx = 1;
        gridBagConstraints115.gridy = 5;
        gridBagConstraints115.gridwidth = 2;
        gridBagConstraints115.fill = 3;
        jPanel56.add((Component)jPanel58, gridBagConstraints115);
        this.igtRandomizeGivenPokemonOnlyRadioButton = jRadioButton44 = new JRadioButton();
        ((Component)jRadioButton44).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton44, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.igtRandomizeGivenPokemonOnlyRadioButton.text"));
        jRadioButton44.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.igtRandomizeGivenPokemonOnlyRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints116 = new GridBagConstraints();
        gridBagConstraints116.gridx = 1;
        gridBagConstraints116.gridy = 2;
        gridBagConstraints116.anchor = 17;
        jPanel56.add((Component)jRadioButton44, gridBagConstraints116);
        this.igtRandomizeBothRequestedGivenRadioButton = jRadioButton43 = new JRadioButton();
        ((Component)jRadioButton43).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton43, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.igtRandomizeBothRequestedGivenRadioButton.text"));
        jRadioButton43.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.igtRandomizeBothRequestedGivenRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints117 = new GridBagConstraints();
        gridBagConstraints117.gridx = 1;
        gridBagConstraints117.gridy = 3;
        gridBagConstraints117.anchor = 17;
        jPanel56.add((Component)jRadioButton43, gridBagConstraints117);
        JPanel jPanel59 = new JPanel();
        GridBagConstraints gridBagConstraints118 = new GridBagConstraints();
        gridBagConstraints118.gridx = 0;
        gridBagConstraints118.gridy = 1;
        gridBagConstraints118.fill = 2;
        jPanel56.add((Component)jPanel59, gridBagConstraints118);
        JPanel jPanel60 = new JPanel();
        GridBagConstraints gridBagConstraints119 = new GridBagConstraints();
        gridBagConstraints119.gridx = 0;
        gridBagConstraints119.gridy = 0;
        gridBagConstraints119.fill = 3;
        jPanel56.add((Component)jPanel60, gridBagConstraints119);
        this.igtRandomizeNicknamesCheckBox = jCheckBox92 = new JCheckBox();
        ((Component)jCheckBox92).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox92, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.igtRandomizeNicknamesCheckBox.text"));
        jCheckBox92.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.igtRandomizeNicknamesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints120 = new GridBagConstraints();
        gridBagConstraints120.gridx = 2;
        gridBagConstraints120.gridy = 1;
        gridBagConstraints120.weightx = 0.8;
        gridBagConstraints120.anchor = 17;
        jPanel56.add((Component)jCheckBox92, gridBagConstraints120);
        this.igtRandomizeOTsCheckBox = jCheckBox91 = new JCheckBox();
        ((Component)jCheckBox91).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox91, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.igtRandomizeOTsCheckBox.text"));
        jCheckBox91.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.igtRandomizeOTsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints121 = new GridBagConstraints();
        gridBagConstraints121.gridx = 2;
        gridBagConstraints121.gridy = 2;
        gridBagConstraints121.anchor = 17;
        jPanel56.add((Component)jCheckBox91, gridBagConstraints121);
        this.igtRandomizeIVsCheckBox = jCheckBox90 = new JCheckBox();
        ((Component)jCheckBox90).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox90, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.igtRandomizeIVsCheckBox.text"));
        jCheckBox90.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.igtRandomizeIVsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints122 = new GridBagConstraints();
        gridBagConstraints122.gridx = 2;
        gridBagConstraints122.gridy = 3;
        gridBagConstraints122.anchor = 17;
        jPanel56.add((Component)jCheckBox90, gridBagConstraints122);
        this.igtRandomizeItemsCheckBox = jCheckBox89 = new JCheckBox();
        ((Component)jCheckBox89).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox89, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.igtRandomizeItemsCheckBox.text"));
        jCheckBox89.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.igtRandomizeItemsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints123 = new GridBagConstraints();
        gridBagConstraints123.gridx = 2;
        gridBagConstraints123.gridy = 4;
        gridBagConstraints123.anchor = 17;
        jPanel56.add((Component)jCheckBox89, gridBagConstraints123);
        JPanel jPanel61 = new JPanel();
        jPanel61.setLayout(new GridBagLayout());
        jTabbedPane.addTab(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.movesMovesetsPanel"), null, jPanel61, null);
        JPanel jPanel62 = new JPanel();
        jPanel62.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints124 = new GridBagConstraints();
        gridBagConstraints124.gridx = 1;
        gridBagConstraints124.gridy = 1;
        gridBagConstraints124.weightx = 0.1;
        gridBagConstraints124.fill = 1;
        jPanel61.add((Component)jPanel62, gridBagConstraints124);
        jPanel62.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mdPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel62.getFont()), null));
        this.mdRandomizeMovePowerCheckBox = jCheckBox88 = new JCheckBox();
        ((Component)jCheckBox88).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox88, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mdRandomizeMovePowerCheckBox.text"));
        jCheckBox88.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mdRandomizeMovePowerCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints125 = new GridBagConstraints();
        gridBagConstraints125.gridx = 1;
        gridBagConstraints125.gridy = 1;
        gridBagConstraints125.weightx = 0.1;
        gridBagConstraints125.anchor = 17;
        jPanel62.add((Component)jCheckBox88, gridBagConstraints125);
        JPanel jPanel63 = new JPanel();
        GridBagConstraints gridBagConstraints126 = new GridBagConstraints();
        gridBagConstraints126.gridx = 4;
        gridBagConstraints126.gridy = 1;
        gridBagConstraints126.fill = 2;
        jPanel62.add((Component)jPanel63, gridBagConstraints126);
        JPanel jPanel64 = new JPanel();
        GridBagConstraints gridBagConstraints127 = new GridBagConstraints();
        gridBagConstraints127.gridx = 1;
        gridBagConstraints127.gridy = 5;
        gridBagConstraints127.fill = 3;
        jPanel62.add((Component)jPanel64, gridBagConstraints127);
        JPanel jPanel65 = new JPanel();
        GridBagConstraints gridBagConstraints128 = new GridBagConstraints();
        gridBagConstraints128.gridx = 0;
        gridBagConstraints128.gridy = 1;
        gridBagConstraints128.fill = 2;
        jPanel62.add((Component)jPanel65, gridBagConstraints128);
        JPanel jPanel66 = new JPanel();
        GridBagConstraints gridBagConstraints129 = new GridBagConstraints();
        gridBagConstraints129.gridx = 0;
        gridBagConstraints129.gridy = 0;
        gridBagConstraints129.fill = 3;
        jPanel62.add((Component)jPanel66, gridBagConstraints129);
        this.mdRandomizeMoveAccuracyCheckBox = jCheckBox87 = new JCheckBox();
        ((Component)jCheckBox87).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox87, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mdRandomizeMoveAccuracyCheckBox.text"));
        jCheckBox87.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mdRandomizeMoveAccuracyCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints130 = new GridBagConstraints();
        gridBagConstraints130.gridx = 1;
        gridBagConstraints130.gridy = 2;
        gridBagConstraints130.anchor = 17;
        jPanel62.add((Component)jCheckBox87, gridBagConstraints130);
        this.mdRandomizeMovePPCheckBox = jCheckBox86 = new JCheckBox();
        ((Component)jCheckBox86).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox86, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mdRandomizeMovePPCheckBox.text"));
        jCheckBox86.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mdRandomizeMovePPCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints131 = new GridBagConstraints();
        gridBagConstraints131.gridx = 1;
        gridBagConstraints131.gridy = 3;
        gridBagConstraints131.anchor = 17;
        jPanel62.add((Component)jCheckBox86, gridBagConstraints131);
        this.mdRandomizeMoveTypesCheckBox = jCheckBox85 = new JCheckBox();
        ((Component)jCheckBox85).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox85, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mdRandomizeMoveTypesCheckBox.text"));
        jCheckBox85.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mdRandomizeMoveTypesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints132 = new GridBagConstraints();
        gridBagConstraints132.gridx = 1;
        gridBagConstraints132.gridy = 4;
        gridBagConstraints132.anchor = 17;
        jPanel62.add((Component)jCheckBox85, gridBagConstraints132);
        this.mdRandomizeMoveCategoryCheckBox = jCheckBox84 = new JCheckBox();
        ((Component)jCheckBox84).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox84, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mdRandomizeMoveCategoryCheckBox.text"));
        jCheckBox84.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mdRandomizeMoveCategoryCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints133 = new GridBagConstraints();
        gridBagConstraints133.gridx = 2;
        gridBagConstraints133.gridy = 1;
        gridBagConstraints133.gridwidth = 2;
        gridBagConstraints133.weightx = 0.6;
        gridBagConstraints133.anchor = 17;
        jPanel62.add((Component)jCheckBox84, gridBagConstraints133);
        this.mdUpdateMovesCheckBox = jCheckBox83 = new JCheckBox();
        ((Component)jCheckBox83).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox83, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mdUpdateMovesCheckBox.text"));
        jCheckBox83.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mdUpdateMovesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints134 = new GridBagConstraints();
        gridBagConstraints134.gridx = 2;
        gridBagConstraints134.gridy = 4;
        gridBagConstraints134.anchor = 17;
        jPanel62.add((Component)jCheckBox83, gridBagConstraints134);
        JComboBox jComboBox7 = new JComboBox();
        this.mdUpdateComboBox = jComboBox7;
        ((Component)jComboBox7).setEnabled(false);
        DefaultComboBoxModel<String> defaultComboBoxModel6 = new DefaultComboBoxModel<String>();
        defaultComboBoxModel6.addElement("--");
        jComboBox7.setModel(defaultComboBoxModel6);
        GridBagConstraints gridBagConstraints135 = new GridBagConstraints();
        gridBagConstraints135.gridx = 3;
        gridBagConstraints135.gridy = 4;
        gridBagConstraints135.anchor = 17;
        gridBagConstraints135.insets = new Insets(0, 5, 0, 0);
        jPanel62.add(jComboBox7, gridBagConstraints135);
        JPanel jPanel67 = new JPanel();
        GridBagConstraints gridBagConstraints136 = new GridBagConstraints();
        gridBagConstraints136.gridx = 2;
        gridBagConstraints136.gridy = 1;
        gridBagConstraints136.fill = 2;
        jPanel61.add((Component)jPanel67, gridBagConstraints136);
        JPanel jPanel68 = new JPanel();
        GridBagConstraints gridBagConstraints137 = new GridBagConstraints();
        gridBagConstraints137.gridx = 1;
        gridBagConstraints137.gridy = 3;
        gridBagConstraints137.weighty = 0.1;
        gridBagConstraints137.fill = 3;
        jPanel61.add((Component)jPanel68, gridBagConstraints137);
        JPanel jPanel69 = new JPanel();
        GridBagConstraints gridBagConstraints138 = new GridBagConstraints();
        gridBagConstraints138.gridx = 0;
        gridBagConstraints138.gridy = 1;
        gridBagConstraints138.fill = 2;
        jPanel61.add((Component)jPanel69, gridBagConstraints138);
        JPanel jPanel70 = new JPanel();
        GridBagConstraints gridBagConstraints139 = new GridBagConstraints();
        gridBagConstraints139.gridx = 0;
        gridBagConstraints139.gridy = 0;
        gridBagConstraints139.fill = 3;
        jPanel61.add((Component)jPanel70, gridBagConstraints139);
        JPanel jPanel71 = new JPanel();
        jPanel71.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints140 = new GridBagConstraints();
        gridBagConstraints140.gridx = 1;
        gridBagConstraints140.gridy = 2;
        gridBagConstraints140.fill = 1;
        jPanel61.add((Component)jPanel71, gridBagConstraints140);
        jPanel71.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel71.getFont()), null));
        this.pmsUnchangedRadioButton = jRadioButton42 = new JRadioButton();
        ((Component)jRadioButton42).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton42, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsUnchangedRadioButton.text"));
        jRadioButton42.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints141 = new GridBagConstraints();
        gridBagConstraints141.gridx = 1;
        gridBagConstraints141.gridy = 1;
        gridBagConstraints141.weightx = 0.1;
        gridBagConstraints141.anchor = 17;
        jPanel71.add((Component)jRadioButton42, gridBagConstraints141);
        JPanel jPanel72 = new JPanel();
        GridBagConstraints gridBagConstraints142 = new GridBagConstraints();
        gridBagConstraints142.gridx = 4;
        gridBagConstraints142.gridy = 1;
        gridBagConstraints142.fill = 2;
        jPanel71.add((Component)jPanel72, gridBagConstraints142);
        JPanel jPanel73 = new JPanel();
        GridBagConstraints gridBagConstraints143 = new GridBagConstraints();
        gridBagConstraints143.gridx = 1;
        gridBagConstraints143.gridy = 8;
        gridBagConstraints143.fill = 3;
        jPanel71.add((Component)jPanel73, gridBagConstraints143);
        JPanel jPanel74 = new JPanel();
        GridBagConstraints gridBagConstraints144 = new GridBagConstraints();
        gridBagConstraints144.gridx = 0;
        gridBagConstraints144.gridy = 1;
        gridBagConstraints144.fill = 2;
        jPanel71.add((Component)jPanel74, gridBagConstraints144);
        JPanel jPanel75 = new JPanel();
        GridBagConstraints gridBagConstraints145 = new GridBagConstraints();
        gridBagConstraints145.gridx = 0;
        gridBagConstraints145.gridy = 0;
        gridBagConstraints145.fill = 3;
        jPanel71.add((Component)jPanel75, gridBagConstraints145);
        this.pmsRandomPreferringSameTypeRadioButton = jRadioButton41 = new JRadioButton();
        ((Component)jRadioButton41).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton41, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsRandomPreferringSameTypeRadioButton.text"));
        jRadioButton41.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsRandomPreferringSameTypeRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints146 = new GridBagConstraints();
        gridBagConstraints146.gridx = 1;
        gridBagConstraints146.gridy = 2;
        gridBagConstraints146.anchor = 17;
        jPanel71.add((Component)jRadioButton41, gridBagConstraints146);
        this.pmsRandomCompletelyRadioButton = jRadioButton40 = new JRadioButton();
        ((Component)jRadioButton40).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton40, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsRandomCompletelyRadioButton.text"));
        jRadioButton40.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsRandomCompletelyRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints147 = new GridBagConstraints();
        gridBagConstraints147.gridx = 1;
        gridBagConstraints147.gridy = 3;
        gridBagConstraints147.anchor = 17;
        jPanel71.add((Component)jRadioButton40, gridBagConstraints147);
        this.pmsMetronomeOnlyModeRadioButton = jRadioButton39 = new JRadioButton();
        ((Component)jRadioButton39).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton39, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsMetronomeOnlyModeRadioButton.text"));
        jRadioButton39.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsMetronomeOnlyModeRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints148 = new GridBagConstraints();
        gridBagConstraints148.gridx = 1;
        gridBagConstraints148.gridy = 4;
        gridBagConstraints148.anchor = 17;
        jPanel71.add((Component)jRadioButton39, gridBagConstraints148);
        this.pmsGuaranteedLevel1MovesCheckBox = jCheckBox82 = new JCheckBox();
        ((Component)jCheckBox82).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox82, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsGuaranteedLevel1MovesCheckBox.text"));
        jCheckBox82.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsGuaranteedLevel1MovesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints149 = new GridBagConstraints();
        gridBagConstraints149.gridx = 2;
        gridBagConstraints149.gridy = 1;
        gridBagConstraints149.anchor = 17;
        jPanel71.add((Component)jCheckBox82, gridBagConstraints149);
        this.pmsReorderDamagingMovesCheckBox = jCheckBox81 = new JCheckBox();
        ((Component)jCheckBox81).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox81, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsReorderDamagingMovesCheckBox.text"));
        jCheckBox81.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsReorderDamagingMovesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints150 = new GridBagConstraints();
        gridBagConstraints150.gridx = 2;
        gridBagConstraints150.gridy = 2;
        gridBagConstraints150.anchor = 17;
        jPanel71.add((Component)jCheckBox81, gridBagConstraints150);
        this.pmsNoGameBreakingMovesCheckBox = jCheckBox80 = new JCheckBox();
        ((Component)jCheckBox80).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox80, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsNoGameBreakingMovesCheckBox.text"));
        jCheckBox80.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsNoGameBreakingMovesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints151 = new GridBagConstraints();
        gridBagConstraints151.gridx = 2;
        gridBagConstraints151.gridy = 3;
        gridBagConstraints151.anchor = 17;
        jPanel71.add((Component)jCheckBox80, gridBagConstraints151);
        this.pmsForceGoodDamagingCheckBox = jCheckBox79 = new JCheckBox();
        ((Component)jCheckBox79).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox79, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsForceGoodDamagingCheckBox.text"));
        jCheckBox79.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsForceGoodDamagingCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints152 = new GridBagConstraints();
        gridBagConstraints152.gridx = 2;
        gridBagConstraints152.gridy = 4;
        gridBagConstraints152.gridwidth = 2;
        gridBagConstraints152.anchor = 17;
        jPanel71.add((Component)jCheckBox79, gridBagConstraints152);
        this.pmsGuaranteedLevel1MovesSlider = jSlider9 = new JSlider();
        ((Component)jSlider9).setEnabled(false);
        jSlider9.setMajorTickSpacing(1);
        jSlider9.setMaximum(4);
        jSlider9.setMinimum(2);
        jSlider9.setPaintLabels(true);
        jSlider9.setPaintTicks(false);
        jSlider9.setSnapToTicks(true);
        jSlider9.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsGuaranteedLevel1MovesSlider.toolTipText"));
        jSlider9.setValue(2);
        jSlider9.setValueIsAdjusting(false);
        GridBagConstraints gridBagConstraints153 = new GridBagConstraints();
        gridBagConstraints153.gridx = 3;
        gridBagConstraints153.gridy = 1;
        gridBagConstraints153.gridheight = 2;
        gridBagConstraints153.anchor = 18;
        gridBagConstraints153.fill = 2;
        gridBagConstraints153.insets = new Insets(0, 10, 0, 0);
        jPanel71.add((Component)jSlider9, gridBagConstraints153);
        this.pmsForceGoodDamagingSlider = jSlider8 = new JSlider();
        ((Component)jSlider8).setEnabled(false);
        jSlider8.setMajorTickSpacing(20);
        jSlider8.setMinorTickSpacing(5);
        jSlider8.setPaintLabels(true);
        jSlider8.setPaintTicks(true);
        jSlider8.setSnapToTicks(true);
        jSlider8.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsForceGoodDamagingSlider.toolTipText"));
        jSlider8.setValue(0);
        GridBagConstraints gridBagConstraints154 = new GridBagConstraints();
        gridBagConstraints154.gridx = 2;
        gridBagConstraints154.gridy = 5;
        gridBagConstraints154.gridwidth = 2;
        gridBagConstraints154.anchor = 17;
        jPanel71.add((Component)jSlider8, gridBagConstraints154);
        this.pmsEvolutionMovesCheckBox = jCheckBox78 = new JCheckBox();
        ((Component)jCheckBox78).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox78, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsEvolutionMovesCheckBox.text"));
        jCheckBox78.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsEvolutionMovesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints155 = new GridBagConstraints();
        gridBagConstraints155.gridx = 2;
        gridBagConstraints155.gridy = 6;
        gridBagConstraints155.anchor = 17;
        jPanel71.add((Component)jCheckBox78, gridBagConstraints155);

        this.pmsEarlyGameMoveSafetyCheckBox = new JCheckBox();
        this.pmsEarlyGameMoveSafetyCheckBox.setEnabled(false);
        this.$$$loadButtonText$$$(this.pmsEarlyGameMoveSafetyCheckBox, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsEarlyGameMoveSafetyCheckBox.text"));
        this.pmsEarlyGameMoveSafetyCheckBox.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.pmsEarlyGameMoveSafetyCheckBox.toolTipText"));
        GridBagConstraints gbcPmsSafety = new GridBagConstraints();
        gbcPmsSafety.gridx = 2;
        gbcPmsSafety.gridy = 7;
        gbcPmsSafety.anchor = 17;
        jPanel71.add(this.pmsEarlyGameMoveSafetyCheckBox, gbcPmsSafety);
        JPanel jPanel76 = new JPanel();
        jPanel76.setLayout(new GridBagLayout());
        jTabbedPane.addTab(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.foePokemonPanel.title"), null, jPanel76, null);
        JPanel jPanel77 = new JPanel();
        jPanel77.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints156 = new GridBagConstraints();
        gridBagConstraints156.gridx = 1;
        gridBagConstraints156.gridy = 1;
        gridBagConstraints156.weightx = 0.1;
        gridBagConstraints156.fill = 1;
        jPanel76.add((Component)jPanel77, gridBagConstraints156);
        jPanel77.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel77.getFont()), null));
        JPanel jPanel78 = new JPanel();
        GridBagConstraints gridBagConstraints157 = new GridBagConstraints();
        gridBagConstraints157.gridx = 0;
        gridBagConstraints157.gridy = 1;
        gridBagConstraints157.fill = 2;
        jPanel77.add((Component)jPanel78, gridBagConstraints157);
        JPanel jPanel79 = new JPanel();
        GridBagConstraints gridBagConstraints158 = new GridBagConstraints();
        gridBagConstraints158.gridx = 0;
        gridBagConstraints158.gridy = 0;
        gridBagConstraints158.fill = 3;
        jPanel77.add((Component)jPanel79, gridBagConstraints158);
        this.tpRivalCarriesStarterCheckBox = jCheckBox77 = new JCheckBox();
        ((Component)jCheckBox77).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox77, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpRivalCarriesStarterCheckBox.text"));
        jCheckBox77.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpRivalCarriesStarterCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints159 = new GridBagConstraints();
        gridBagConstraints159.gridx = 5;
        gridBagConstraints159.gridy = 1;
        gridBagConstraints159.weightx = 0.1;
        gridBagConstraints159.anchor = 17;
        jPanel77.add((Component)jCheckBox77, gridBagConstraints159);
        this.tpSimilarStrengthCheckBox = jCheckBox76 = new JCheckBox();
        ((Component)jCheckBox76).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox76, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpSimilarStrengthCheckBox.text"));
        jCheckBox76.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpSimilarStrengthCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints160 = new GridBagConstraints();
        gridBagConstraints160.gridx = 5;
        gridBagConstraints160.gridy = 2;
        gridBagConstraints160.anchor = 17;
        jPanel77.add((Component)jCheckBox76, gridBagConstraints160);
        this.tpRandomizeTrainerNamesCheckBox = jCheckBox75 = new JCheckBox();
        ((Component)jCheckBox75).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox75, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpRandomizeTrainerNamesCheckBox.text"));
        jCheckBox75.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpRandomizeTrainerNamesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints161 = new GridBagConstraints();
        gridBagConstraints161.gridx = 6;
        gridBagConstraints161.gridy = 1;
        gridBagConstraints161.gridwidth = 2;
        gridBagConstraints161.weightx = 0.1;
        gridBagConstraints161.anchor = 17;
        jPanel77.add((Component)jCheckBox75, gridBagConstraints161);
        this.tpRandomizeTrainerClassNamesCheckBox = jCheckBox74 = new JCheckBox();
        ((Component)jCheckBox74).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox74, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpRandomizeTrainerClassNamesCheckBox.text"));
        jCheckBox74.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpRandomizeTrainerClassNamesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints162 = new GridBagConstraints();
        gridBagConstraints162.gridx = 6;
        gridBagConstraints162.gridy = 2;
        gridBagConstraints162.gridwidth = 2;
        gridBagConstraints162.anchor = 17;
        jPanel77.add((Component)jCheckBox74, gridBagConstraints162);
        this.tpForceFullyEvolvedAtCheckBox = jCheckBox73 = new JCheckBox();
        ((Component)jCheckBox73).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox73, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpForceFullyEvolvedAtCheckBox.text"));
        jCheckBox73.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpForceFullyEvolvedAtCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints163 = new GridBagConstraints();
        gridBagConstraints163.gridx = 6;
        gridBagConstraints163.gridy = 4;
        gridBagConstraints163.gridwidth = 2;
        gridBagConstraints163.anchor = 17;
        jPanel77.add((Component)jCheckBox73, gridBagConstraints163);
        this.tpForceFullyEvolvedAtSlider = jSlider7 = new JSlider();
        ((Component)jSlider7).setEnabled(false);
        jSlider7.setMajorTickSpacing(5);
        jSlider7.setMaximum(65);
        jSlider7.setMinimum(30);
        jSlider7.setMinorTickSpacing(1);
        jSlider7.setPaintLabels(true);
        jSlider7.setPaintTicks(true);
        jSlider7.setSnapToTicks(true);
        jSlider7.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpForceFullyEvolvedAtSlider.toolTipText"));
        jSlider7.setValue(30);
        GridBagConstraints gridBagConstraints164 = new GridBagConstraints();
        gridBagConstraints164.gridx = 6;
        gridBagConstraints164.gridy = 5;
        gridBagConstraints164.gridwidth = 2;
        gridBagConstraints164.gridheight = 2;
        gridBagConstraints164.anchor = 18;
        gridBagConstraints164.fill = 2;
        jPanel77.add((Component)jSlider7, gridBagConstraints164);
        this.tpPercentageLevelModifierSlider = jSlider6 = new JSlider();
        ((Component)jSlider6).setEnabled(false);
        jSlider6.setMajorTickSpacing(10);
        jSlider6.setMaximum(50);
        jSlider6.setMinimum(-50);
        jSlider6.setMinorTickSpacing(2);
        jSlider6.setPaintLabels(true);
        jSlider6.setPaintTicks(true);
        jSlider6.setSnapToTicks(true);
        jSlider6.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpPercentageLevelModifierSlider.toolTipText"));
        jSlider6.setValue(0);
        GridBagConstraints gridBagConstraints165 = new GridBagConstraints();
        gridBagConstraints165.gridx = 6;
        gridBagConstraints165.gridy = 8;
        gridBagConstraints165.gridwidth = 2;
        gridBagConstraints165.gridheight = 2;
        gridBagConstraints165.anchor = 17;
        gridBagConstraints165.fill = 2;
        jPanel77.add((Component)jSlider6, gridBagConstraints165);
        this.tpPercentageLevelModifierCheckBox = jCheckBox72 = new JCheckBox();
        ((Component)jCheckBox72).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox72, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpPercentageLevelModifierCheckBox.text"));
        jCheckBox72.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpPercentageLevelModifierCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints166 = new GridBagConstraints();
        gridBagConstraints166.gridx = 6;
        gridBagConstraints166.gridy = 7;
        gridBagConstraints166.gridwidth = 2;
        gridBagConstraints166.anchor = 17;
        jPanel77.add((Component)jCheckBox72, gridBagConstraints166);
        JPanel jPanel80 = new JPanel();
        GridBagConstraints gridBagConstraints167 = new GridBagConstraints();
        gridBagConstraints167.gridx = 8;
        gridBagConstraints167.gridy = 0;
        gridBagConstraints167.fill = 2;
        jPanel77.add((Component)jPanel80, gridBagConstraints167);
        this.tpWeightTypesCheckBox = jCheckBox71 = new JCheckBox();
        ((Component)jCheckBox71).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox71, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpWeightTypesCheckBox.text"));
        jCheckBox71.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpWeightTypesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints168 = new GridBagConstraints();
        gridBagConstraints168.gridx = 5;
        gridBagConstraints168.gridy = 3;
        gridBagConstraints168.anchor = 17;
        jPanel77.add((Component)jCheckBox71, gridBagConstraints168);
        this.tpDontUseLegendariesCheckBox = jCheckBox70 = new JCheckBox();
        ((Component)jCheckBox70).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox70, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpDontUseLegendariesCheckBox.text"));
        GridBagConstraints gridBagConstraints169 = new GridBagConstraints();
        gridBagConstraints169.gridx = 5;
        gridBagConstraints169.gridy = 4;
        gridBagConstraints169.anchor = 17;
        jPanel77.add((Component)jCheckBox70, gridBagConstraints169);
        this.tpNoEarlyWonderGuardCheckBox = jCheckBox69 = new JCheckBox();
        ((Component)jCheckBox69).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox69, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpNoEarlyWonderGuardCheckBox.text"));
        jCheckBox69.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpNoEarlyWonderGuardCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints170 = new GridBagConstraints();
        gridBagConstraints170.gridx = 5;
        gridBagConstraints170.gridy = 5;
        gridBagConstraints170.anchor = 17;
        jPanel77.add((Component)jCheckBox69, gridBagConstraints170);
        this.tpAllowAlternateFormesCheckBox = jCheckBox68 = new JCheckBox();
        ((Component)jCheckBox68).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox68, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpAllowAlternateFormesCheckBox.text"));
        jCheckBox68.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpAllowAlternateFormesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints171 = new GridBagConstraints();
        gridBagConstraints171.gridx = 5;
        gridBagConstraints171.gridy = 6;
        gridBagConstraints171.anchor = 17;
        jPanel77.add((Component)jCheckBox68, gridBagConstraints171);
        this.tpSwapMegaEvosCheckBox = jCheckBox67 = new JCheckBox();
        ((Component)jCheckBox67).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox67, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpSwapMegaEvosCheckBox.text"));
        jCheckBox67.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpSwapMegaEvosCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints172 = new GridBagConstraints();
        gridBagConstraints172.gridx = 5;
        gridBagConstraints172.gridy = 7;
        gridBagConstraints172.anchor = 17;
        jPanel77.add((Component)jCheckBox67, gridBagConstraints172);
        this.tpRandomShinyTrainerPokemonCheckBox = jCheckBox66 = new JCheckBox();
        ((Component)jCheckBox66).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox66, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpRandomShinyTrainerPokemonCheckBox.text"));
        jCheckBox66.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpRandomShinyTrainerPokemonCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints173 = new GridBagConstraints();
        gridBagConstraints173.gridx = 5;
        gridBagConstraints173.gridy = 8;
        gridBagConstraints173.anchor = 18;
        jPanel77.add((Component)jCheckBox66, gridBagConstraints173);
        JPanel jPanel81 = new JPanel();
        GridBagConstraints gridBagConstraints174 = new GridBagConstraints();
        gridBagConstraints174.gridx = 0;
        gridBagConstraints174.gridy = 12;
        gridBagConstraints174.fill = 3;
        jPanel77.add((Component)jPanel81, gridBagConstraints174);

        this.tpKeepLegendariesSeparateCheckBox = new JCheckBox();
        this.tpKeepLegendariesSeparateCheckBox.setEnabled(false);
        this.$$$loadButtonText$$$(this.tpKeepLegendariesSeparateCheckBox, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpKeepLegendariesSeparateCheckBox.text"));
        this.tpKeepLegendariesSeparateCheckBox.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpKeepLegendariesSeparateCheckBox.toolTipText"));
        GridBagConstraints gbcTpLegSep = new GridBagConstraints();
        gbcTpLegSep.gridx = 5;
        gbcTpLegSep.gridy = 9;
        gbcTpLegSep.anchor = 17;
        jPanel77.add(this.tpKeepLegendariesSeparateCheckBox, gbcTpLegSep);

        this.tpEvoStageLabel = new JLabel();
        this.tpEvoStageLabel.setEnabled(false);
        this.$$$loadLabelText$$$(this.tpEvoStageLabel, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpEvoStageLabel.text"));
        GridBagConstraints gbcTpStageLbl = new GridBagConstraints();
        gbcTpStageLbl.gridx = 5;
        gbcTpStageLbl.gridy = 10;
        gbcTpStageLbl.anchor = 17;
        gbcTpStageLbl.insets = new Insets(4, 2, 0, 4);
        jPanel77.add(this.tpEvoStageLabel, gbcTpStageLbl);

        this.tpEvoStageComboBox = new JComboBox<>();
        this.tpEvoStageComboBox.setEnabled(false);
        this.tpEvoStageComboBox.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpEvoStageComboBox.toolTipText"));
        GridBagConstraints gbcTpStageCb = new GridBagConstraints();
        gbcTpStageCb.gridx = 5;
        gbcTpStageCb.gridy = 11;
        gbcTpStageCb.anchor = 17;
        gbcTpStageCb.insets = new Insets(2, 2, 2, 4);
        jPanel77.add(this.tpEvoStageComboBox, gbcTpStageCb);
        this.tpEliteFourUniquePokemonCheckBox = jCheckBox65 = new JCheckBox();
        ((Component)jCheckBox65).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox65, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpEliteFourUniquePokemonCheckBox.text"));
        jCheckBox65.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpEliteFourUniquePokemonCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints175 = new GridBagConstraints();
        gridBagConstraints175.gridx = 6;
        gridBagConstraints175.gridy = 10;
        gridBagConstraints175.anchor = 17;
        jPanel77.add((Component)jCheckBox65, gridBagConstraints175);
        this.tpEliteFourUniquePokemonSpinner = jSpinner4 = new JSpinner();
        ((Component)jSpinner4).setEnabled(false);
        GridBagConstraints gridBagConstraints176 = new GridBagConstraints();
        gridBagConstraints176.gridx = 7;
        gridBagConstraints176.gridy = 10;
        gridBagConstraints176.anchor = 17;
        gridBagConstraints176.fill = 2;
        jPanel77.add((Component)jSpinner4, gridBagConstraints176);
        this.tpComboBox = jComboBox = new JComboBox();
        ((Component)jComboBox).setEnabled(false);
        DefaultComboBoxModel<String> defaultComboBoxModel7 = new DefaultComboBoxModel<String>();
        defaultComboBoxModel7.addElement("Unchanged");
        jComboBox.setModel(defaultComboBoxModel7);
        GridBagConstraints gridBagConstraints177 = new GridBagConstraints();
        gridBagConstraints177.gridx = 1;
        gridBagConstraints177.gridy = 1;
        gridBagConstraints177.gridwidth = 3;
        gridBagConstraints177.anchor = 17;
        gridBagConstraints177.fill = 2;
        jPanel77.add(jComboBox, gridBagConstraints177);
        this.tpDoubleBattleModeCheckBox = jCheckBox64 = new JCheckBox();
        ((Component)jCheckBox64).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox64, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpDoubleBattleModeCheckBox.text"));
        jCheckBox64.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpDoubleBattleModeCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints178 = new GridBagConstraints();
        gridBagConstraints178.gridx = 1;
        gridBagConstraints178.gridy = 2;
        gridBagConstraints178.gridwidth = 4;
        gridBagConstraints178.anchor = 17;
        jPanel77.add((Component)jCheckBox64, gridBagConstraints178);
        this.tpAdditionalPokemonForLabel = jLabel8 = new JLabel();
        this.$$$loadLabelText$$$(jLabel8, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpAddMorePokemonForLabel.text"));
        GridBagConstraints gridBagConstraints179 = new GridBagConstraints();
        gridBagConstraints179.gridx = 1;
        gridBagConstraints179.gridy = 4;
        gridBagConstraints179.gridwidth = 4;
        gridBagConstraints179.anchor = 16;
        jPanel77.add((Component)jLabel8, gridBagConstraints179);
        this.tpBossTrainersCheckBox = jCheckBox63 = new JCheckBox();
        ((Component)jCheckBox63).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox63, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpBossTrainersCheckBox.text"));
        jCheckBox63.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpBossTrainersCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints180 = new GridBagConstraints();
        gridBagConstraints180.gridx = 1;
        gridBagConstraints180.gridy = 5;
        gridBagConstraints180.gridwidth = 2;
        gridBagConstraints180.anchor = 17;
        jPanel77.add((Component)jCheckBox63, gridBagConstraints180);
        this.tpImportantTrainersCheckBox = jCheckBox62 = new JCheckBox();
        ((Component)jCheckBox62).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox62, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpImportantTrainersCheckBox.text"));
        jCheckBox62.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpImportantTrainersCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints181 = new GridBagConstraints();
        gridBagConstraints181.gridx = 3;
        gridBagConstraints181.gridy = 5;
        gridBagConstraints181.anchor = 17;
        jPanel77.add((Component)jCheckBox62, gridBagConstraints181);
        this.tpRegularTrainersCheckBox = jCheckBox61 = new JCheckBox();
        ((Component)jCheckBox61).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox61, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpRegularTrainersCheckBox.text"));
        jCheckBox61.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpRegularTrainersCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints182 = new GridBagConstraints();
        gridBagConstraints182.gridx = 4;
        gridBagConstraints182.gridy = 5;
        gridBagConstraints182.anchor = 17;
        jPanel77.add((Component)jCheckBox61, gridBagConstraints182);
        this.tpBossTrainersSpinner = jSpinner3 = new JSpinner();
        ((Component)jSpinner3).setEnabled(false);
        GridBagConstraints gridBagConstraints183 = new GridBagConstraints();
        gridBagConstraints183.gridx = 1;
        gridBagConstraints183.gridy = 6;
        gridBagConstraints183.gridwidth = 2;
        gridBagConstraints183.anchor = 17;
        gridBagConstraints183.ipadx = 10;
        gridBagConstraints183.insets = new Insets(0, 4, 0, 0);
        jPanel77.add((Component)jSpinner3, gridBagConstraints183);
        this.tpImportantTrainersSpinner = jSpinner2 = new JSpinner();
        ((Component)jSpinner2).setEnabled(false);
        GridBagConstraints gridBagConstraints184 = new GridBagConstraints();
        gridBagConstraints184.gridx = 3;
        gridBagConstraints184.gridy = 6;
        gridBagConstraints184.anchor = 17;
        gridBagConstraints184.ipadx = 10;
        gridBagConstraints184.insets = new Insets(0, 4, 0, 0);
        jPanel77.add((Component)jSpinner2, gridBagConstraints184);
        this.tpRegularTrainersSpinner = jSpinner = new JSpinner();
        ((Component)jSpinner).setEnabled(false);
        GridBagConstraints gridBagConstraints185 = new GridBagConstraints();
        gridBagConstraints185.gridx = 4;
        gridBagConstraints185.gridy = 6;
        gridBagConstraints185.anchor = 17;
        gridBagConstraints185.ipadx = 10;
        gridBagConstraints185.insets = new Insets(0, 4, 0, 0);
        jPanel77.add((Component)jSpinner, gridBagConstraints185);
        this.tpHeldItemsLabel = jLabel7 = new JLabel();
        this.$$$loadLabelText$$$(jLabel7, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpHeldItemsLabel.text"));
        GridBagConstraints gridBagConstraints186 = new GridBagConstraints();
        gridBagConstraints186.gridx = 1;
        gridBagConstraints186.gridy = 8;
        gridBagConstraints186.gridwidth = 4;
        gridBagConstraints186.anchor = 17;
        jPanel77.add((Component)jLabel7, gridBagConstraints186);
        this.tpBossTrainersItemsCheckBox = jCheckBox60 = new JCheckBox();
        ((Component)jCheckBox60).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox60, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpBossTrainersItemsCheckBox.text"));
        jCheckBox60.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpBossTrainersItemsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints187 = new GridBagConstraints();
        gridBagConstraints187.gridx = 1;
        gridBagConstraints187.gridy = 9;
        gridBagConstraints187.gridwidth = 2;
        gridBagConstraints187.anchor = 17;
        jPanel77.add((Component)jCheckBox60, gridBagConstraints187);
        this.tpImportantTrainersItemsCheckBox = jCheckBox59 = new JCheckBox();
        ((Component)jCheckBox59).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox59, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpImportantTrainersItemsCheckBox.text"));
        jCheckBox59.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpImportantTrainersItemsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints188 = new GridBagConstraints();
        gridBagConstraints188.gridx = 3;
        gridBagConstraints188.gridy = 9;
        gridBagConstraints188.anchor = 17;
        jPanel77.add((Component)jCheckBox59, gridBagConstraints188);
        this.tpRegularTrainersItemsCheckBox = jCheckBox58 = new JCheckBox();
        ((Component)jCheckBox58).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox58, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpRegularTrainersItemsCheckBox.text"));
        jCheckBox58.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpRegularTrainersItemsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints189 = new GridBagConstraints();
        gridBagConstraints189.gridx = 4;
        gridBagConstraints189.gridy = 9;
        gridBagConstraints189.anchor = 17;
        jPanel77.add((Component)jCheckBox58, gridBagConstraints189);
        this.tpConsumableItemsOnlyCheckBox = jCheckBox57 = new JCheckBox();
        ((Component)jCheckBox57).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox57, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpConsumableItemsOnlyCheckBox.text"));
        jCheckBox57.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpConsumableItemsOnlyCheckBox.tooltip"));
        GridBagConstraints gridBagConstraints190 = new GridBagConstraints();
        gridBagConstraints190.gridx = 1;
        gridBagConstraints190.gridy = 10;
        gridBagConstraints190.gridwidth = 2;
        gridBagConstraints190.anchor = 17;
        jPanel77.add((Component)jCheckBox57, gridBagConstraints190);
        this.tpSensibleItemsCheckBox = jCheckBox56 = new JCheckBox();
        ((Component)jCheckBox56).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox56, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpSensibleItemsCheckBox.text"));
        jCheckBox56.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpSensibleItemsCheckBox.tooltip"));
        GridBagConstraints gridBagConstraints191 = new GridBagConstraints();
        gridBagConstraints191.gridx = 3;
        gridBagConstraints191.gridy = 10;
        gridBagConstraints191.anchor = 17;
        jPanel77.add((Component)jCheckBox56, gridBagConstraints191);
        this.tpHighestLevelGetsItemCheckBox = jCheckBox55 = new JCheckBox();
        ((Component)jCheckBox55).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox55, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpHighestLevelGetsItemCheckBox.text"));
        jCheckBox55.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpHighestLevelGetsItemCheckBox.tooltip"));
        GridBagConstraints gridBagConstraints192 = new GridBagConstraints();
        gridBagConstraints192.gridx = 4;
        gridBagConstraints192.gridy = 10;
        gridBagConstraints192.anchor = 17;
        jPanel77.add((Component)jCheckBox55, gridBagConstraints192);
        this.tpBetterMovesetsCheckBox = jCheckBox54 = new JCheckBox();
        ((Component)jCheckBox54).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox54, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpBetterMovesetsCheckBox.text"));
        jCheckBox54.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tpBetterMovesetsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints193 = new GridBagConstraints();
        gridBagConstraints193.gridx = 1;
        gridBagConstraints193.gridy = 3;
        gridBagConstraints193.gridwidth = 2;
        gridBagConstraints193.anchor = 17;
        jPanel77.add((Component)jCheckBox54, gridBagConstraints193);
        JPanel jPanel82 = new JPanel();
        GridBagConstraints gridBagConstraints194 = new GridBagConstraints();
        gridBagConstraints194.gridx = 2;
        gridBagConstraints194.gridy = 1;
        gridBagConstraints194.fill = 2;
        jPanel76.add((Component)jPanel82, gridBagConstraints194);
        JPanel jPanel83 = new JPanel();
        GridBagConstraints gridBagConstraints195 = new GridBagConstraints();
        gridBagConstraints195.gridx = 1;
        gridBagConstraints195.gridy = 3;
        gridBagConstraints195.weighty = 0.1;
        gridBagConstraints195.fill = 3;
        jPanel76.add((Component)jPanel83, gridBagConstraints195);
        JPanel jPanel84 = new JPanel();
        GridBagConstraints gridBagConstraints196 = new GridBagConstraints();
        gridBagConstraints196.gridx = 0;
        gridBagConstraints196.gridy = 1;
        gridBagConstraints196.fill = 2;
        jPanel76.add((Component)jPanel84, gridBagConstraints196);
        JPanel jPanel85 = new JPanel();
        GridBagConstraints gridBagConstraints197 = new GridBagConstraints();
        gridBagConstraints197.gridx = 0;
        gridBagConstraints197.gridy = 0;
        gridBagConstraints197.fill = 3;
        jPanel76.add((Component)jPanel85, gridBagConstraints197);
        this.totpPanel = jPanel10 = new JPanel();
        jPanel10.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints198 = new GridBagConstraints();
        gridBagConstraints198.gridx = 1;
        gridBagConstraints198.gridy = 2;
        gridBagConstraints198.fill = 1;
        jPanel76.add((Component)jPanel10, gridBagConstraints198);
        jPanel10.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel10.getFont()), null));
        this.totpUnchangedRadioButton = jRadioButton38 = new JRadioButton();
        ((Component)jRadioButton38).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton38, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpUnchangedRadioButton.text"));
        jRadioButton38.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints199 = new GridBagConstraints();
        gridBagConstraints199.gridx = 1;
        gridBagConstraints199.gridy = 1;
        gridBagConstraints199.weightx = 0.01;
        gridBagConstraints199.anchor = 17;
        jPanel10.add((Component)jRadioButton38, gridBagConstraints199);
        JPanel jPanel86 = new JPanel();
        GridBagConstraints gridBagConstraints200 = new GridBagConstraints();
        gridBagConstraints200.gridx = 6;
        gridBagConstraints200.gridy = 1;
        gridBagConstraints200.fill = 2;
        jPanel10.add((Component)jPanel86, gridBagConstraints200);
        JPanel jPanel87 = new JPanel();
        GridBagConstraints gridBagConstraints201 = new GridBagConstraints();
        gridBagConstraints201.gridx = 1;
        gridBagConstraints201.gridy = 5;
        gridBagConstraints201.gridwidth = 2;
        gridBagConstraints201.fill = 3;
        jPanel10.add((Component)jPanel87, gridBagConstraints201);
        JPanel jPanel88 = new JPanel();
        GridBagConstraints gridBagConstraints202 = new GridBagConstraints();
        gridBagConstraints202.gridx = 0;
        gridBagConstraints202.gridy = 1;
        gridBagConstraints202.fill = 2;
        jPanel10.add((Component)jPanel88, gridBagConstraints202);
        JPanel jPanel89 = new JPanel();
        GridBagConstraints gridBagConstraints203 = new GridBagConstraints();
        gridBagConstraints203.gridx = 0;
        gridBagConstraints203.gridy = 0;
        gridBagConstraints203.fill = 3;
        jPanel10.add((Component)jPanel89, gridBagConstraints203);
        this.totpAllyPanel = jPanel9 = new JPanel();
        jPanel9.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints204 = new GridBagConstraints();
        gridBagConstraints204.gridx = 2;
        gridBagConstraints204.gridy = 1;
        gridBagConstraints204.gridheight = 4;
        gridBagConstraints204.fill = 1;
        jPanel10.add((Component)jPanel9, gridBagConstraints204);
        jPanel9.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpAllyPanel.title"), 0, 0, null, null));
        this.totpAllyUnchangedRadioButton = jRadioButton37 = new JRadioButton();
        ((Component)jRadioButton37).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton37, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpAllyUnchangedRadioButton.text"));
        jRadioButton37.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpAllyUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints205 = new GridBagConstraints();
        gridBagConstraints205.gridx = 0;
        gridBagConstraints205.gridy = 0;
        gridBagConstraints205.anchor = 17;
        jPanel9.add((Component)jRadioButton37, gridBagConstraints205);
        this.totpAllyRandomRadioButton = jRadioButton36 = new JRadioButton();
        ((Component)jRadioButton36).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton36, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpAllyRandomRadioButton.text"));
        jRadioButton36.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpAllyRandomRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints206 = new GridBagConstraints();
        gridBagConstraints206.gridx = 0;
        gridBagConstraints206.gridy = 1;
        gridBagConstraints206.anchor = 17;
        jPanel9.add((Component)jRadioButton36, gridBagConstraints206);
        this.totpAllyRandomSimilarStrengthRadioButton = jRadioButton35 = new JRadioButton();
        ((Component)jRadioButton35).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton35, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpAllyRandomSimilarStrengthRadioButton.text"));
        jRadioButton35.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpAllyRandomSimilarStrengthRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints207 = new GridBagConstraints();
        gridBagConstraints207.gridx = 0;
        gridBagConstraints207.gridy = 2;
        gridBagConstraints207.anchor = 17;
        jPanel9.add((Component)jRadioButton35, gridBagConstraints207);
        this.totpAuraPanel = jPanel8 = new JPanel();
        jPanel8.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints208 = new GridBagConstraints();
        gridBagConstraints208.gridx = 3;
        gridBagConstraints208.gridy = 1;
        gridBagConstraints208.gridheight = 4;
        gridBagConstraints208.fill = 1;
        jPanel10.add((Component)jPanel8, gridBagConstraints208);
        jPanel8.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpAuraPanel.title"), 0, 0, null, null));
        this.totpAuraUnchangedRadioButton = jRadioButton34 = new JRadioButton();
        ((Component)jRadioButton34).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton34, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpAuraUnchangedRadioButton.text"));
        jRadioButton34.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpAuraUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints209 = new GridBagConstraints();
        gridBagConstraints209.gridx = 0;
        gridBagConstraints209.gridy = 0;
        gridBagConstraints209.anchor = 17;
        jPanel8.add((Component)jRadioButton34, gridBagConstraints209);
        this.totpAuraRandomRadioButton = jRadioButton33 = new JRadioButton();
        ((Component)jRadioButton33).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton33, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpAuraRandomRadioButton.text"));
        jRadioButton33.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpAuraRandomRadioButton.toolTipText."));
        GridBagConstraints gridBagConstraints210 = new GridBagConstraints();
        gridBagConstraints210.gridx = 0;
        gridBagConstraints210.gridy = 1;
        gridBagConstraints210.anchor = 17;
        jPanel8.add((Component)jRadioButton33, gridBagConstraints210);
        this.totpAuraRandomSameStrengthRadioButton = jRadioButton32 = new JRadioButton();
        ((Component)jRadioButton32).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton32, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpAuraRandomSameStrengthRadioButton.text"));
        jRadioButton32.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpAuraRandomSameStrengthRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints211 = new GridBagConstraints();
        gridBagConstraints211.gridx = 0;
        gridBagConstraints211.gridy = 2;
        gridBagConstraints211.anchor = 17;
        jPanel8.add((Component)jRadioButton32, gridBagConstraints211);
        this.totpPercentageLevelModifierSlider = jSlider5 = new JSlider();
        ((Component)jSlider5).setEnabled(false);
        jSlider5.setMajorTickSpacing(10);
        jSlider5.setMaximum(50);
        jSlider5.setMinimum(-50);
        jSlider5.setMinorTickSpacing(2);
        jSlider5.setPaintLabels(true);
        jSlider5.setPaintTicks(true);
        jSlider5.setSnapToTicks(true);
        jSlider5.setValue(0);
        GridBagConstraints gridBagConstraints212 = new GridBagConstraints();
        gridBagConstraints212.gridx = 4;
        gridBagConstraints212.gridy = 4;
        gridBagConstraints212.anchor = 17;
        gridBagConstraints212.fill = 2;
        jPanel10.add((Component)jSlider5, gridBagConstraints212);
        this.totpPercentageLevelModifierCheckBox = jCheckBox53 = new JCheckBox();
        ((Component)jCheckBox53).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox53, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpPercentageLevelModifierCheckBox.text"));
        jCheckBox53.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpPercentageLevelModifierCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints213 = new GridBagConstraints();
        gridBagConstraints213.gridx = 4;
        gridBagConstraints213.gridy = 3;
        gridBagConstraints213.anchor = 17;
        jPanel10.add((Component)jCheckBox53, gridBagConstraints213);
        this.totpRandomizeHeldItemsCheckBox = jCheckBox52 = new JCheckBox();
        ((Component)jCheckBox52).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox52, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpRandomizeHeldItemsCheckBox.text"));
        jCheckBox52.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpRandomizeHeldItemsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints214 = new GridBagConstraints();
        gridBagConstraints214.gridx = 4;
        gridBagConstraints214.gridy = 1;
        gridBagConstraints214.anchor = 17;
        jPanel10.add((Component)jCheckBox52, gridBagConstraints214);
        this.totpAllowAltFormesCheckBox = jCheckBox51 = new JCheckBox();
        ((Component)jCheckBox51).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox51, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpAllowAltFormesCheckBox.text"));
        jCheckBox51.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpAllowAltFormesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints215 = new GridBagConstraints();
        gridBagConstraints215.gridx = 4;
        gridBagConstraints215.gridy = 2;
        gridBagConstraints215.anchor = 17;
        jPanel10.add((Component)jCheckBox51, gridBagConstraints215);
        this.totpRandomRadioButton = jRadioButton31 = new JRadioButton();
        ((Component)jRadioButton31).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton31, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpRandomRadioButton.text"));
        jRadioButton31.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpRandomRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints216 = new GridBagConstraints();
        gridBagConstraints216.gridx = 1;
        gridBagConstraints216.gridy = 2;
        gridBagConstraints216.anchor = 17;
        jPanel10.add((Component)jRadioButton31, gridBagConstraints216);
        this.totpRandomSimilarStrengthRadioButton = jRadioButton30 = new JRadioButton();
        ((Component)jRadioButton30).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton30, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpRandomSimilarStrengthRadioButton.text"));
        jRadioButton30.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpRandomSimilarStrengthRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints217 = new GridBagConstraints();
        gridBagConstraints217.gridx = 1;
        gridBagConstraints217.gridy = 3;
        gridBagConstraints217.anchor = 17;
        jPanel10.add((Component)jRadioButton30, gridBagConstraints217);

        this.totpKeepLegendariesSeparateCheckBox = new JCheckBox();
        this.totpKeepLegendariesSeparateCheckBox.setEnabled(false);
        this.$$$loadButtonText$$$(this.totpKeepLegendariesSeparateCheckBox, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpKeepLegendariesSeparateCheckBox.text"));
        this.totpKeepLegendariesSeparateCheckBox.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpKeepLegendariesSeparateCheckBox.toolTipText"));
        GridBagConstraints gbcTotpLegSep = new GridBagConstraints();
        gbcTotpLegSep.gridx = 5;
        gbcTotpLegSep.gridy = 1;
        gbcTotpLegSep.anchor = 17;
        gbcTotpLegSep.insets = new Insets(0, 8, 0, 0);
        jPanel10.add(this.totpKeepLegendariesSeparateCheckBox, gbcTotpLegSep);

        this.totpEvoStageLabel = new JLabel();
        this.totpEvoStageLabel.setEnabled(false);
        this.$$$loadLabelText$$$(this.totpEvoStageLabel, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpEvoStageLabel.text"));
        GridBagConstraints gbcTotpStageLbl = new GridBagConstraints();
        gbcTotpStageLbl.gridx = 5;
        gbcTotpStageLbl.gridy = 2;
        gbcTotpStageLbl.anchor = 17;
        gbcTotpStageLbl.insets = new Insets(4, 8, 0, 4);
        jPanel10.add(this.totpEvoStageLabel, gbcTotpStageLbl);

        this.totpEvoStageComboBox = new JComboBox<>();
        this.totpEvoStageComboBox.setEnabled(false);
        this.totpEvoStageComboBox.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.totpEvoStageComboBox.toolTipText"));
        GridBagConstraints gbcTotpStageCb = new GridBagConstraints();
        gbcTotpStageCb.gridx = 5;
        gbcTotpStageCb.gridy = 3;
        gbcTotpStageCb.anchor = 17;
        gbcTotpStageCb.insets = new Insets(2, 8, 2, 4);
        jPanel10.add(this.totpEvoStageComboBox, gbcTotpStageCb);
        JPanel jPanel90 = new JPanel();
        jPanel90.setLayout(new GridBagLayout());
        ((Component)jPanel90).setEnabled(false);
        jTabbedPane.addTab(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wildPokemonPanel.title"), null, jPanel90, null);
        JPanel jPanel91 = new JPanel();
        jPanel91.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints218 = new GridBagConstraints();
        gridBagConstraints218.gridx = 1;
        gridBagConstraints218.gridy = 1;
        gridBagConstraints218.weightx = 0.1;
        gridBagConstraints218.fill = 1;
        jPanel90.add((Component)jPanel91, gridBagConstraints218);
        jPanel91.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel91.getFont()), null));
        this.wpUnchangedRadioButton = jRadioButton29 = new JRadioButton();
        ((Component)jRadioButton29).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton29, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpUnchangedRadioButton.text"));
        jRadioButton29.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints219 = new GridBagConstraints();
        gridBagConstraints219.gridx = 1;
        gridBagConstraints219.gridy = 1;
        gridBagConstraints219.weightx = 0.1;
        gridBagConstraints219.anchor = 17;
        jPanel91.add((Component)jRadioButton29, gridBagConstraints219);
        JPanel jPanel92 = new JPanel();
        GridBagConstraints gridBagConstraints220 = new GridBagConstraints();
        gridBagConstraints220.gridx = 5;
        gridBagConstraints220.gridy = 1;
        gridBagConstraints220.weightx = 0.1;
        gridBagConstraints220.fill = 2;
        jPanel91.add((Component)jPanel92, gridBagConstraints220);
        JPanel jPanel93 = new JPanel();
        GridBagConstraints gridBagConstraints221 = new GridBagConstraints();
        gridBagConstraints221.gridx = 1;
        gridBagConstraints221.gridy = 11;
        gridBagConstraints221.fill = 3;
        jPanel91.add((Component)jPanel93, gridBagConstraints221);
        JPanel jPanel94 = new JPanel();
        GridBagConstraints gridBagConstraints222 = new GridBagConstraints();
        gridBagConstraints222.gridx = 0;
        gridBagConstraints222.gridy = 1;
        gridBagConstraints222.fill = 2;
        jPanel91.add((Component)jPanel94, gridBagConstraints222);
        JPanel jPanel95 = new JPanel();
        GridBagConstraints gridBagConstraints223 = new GridBagConstraints();
        gridBagConstraints223.gridx = 0;
        gridBagConstraints223.gridy = 0;
        gridBagConstraints223.fill = 3;
        jPanel91.add((Component)jPanel95, gridBagConstraints223);
        this.wpRandomRadioButton = jRadioButton28 = new JRadioButton();
        ((Component)jRadioButton28).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton28, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpRandomRadioButton.text"));
        jRadioButton28.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpRandomRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints224 = new GridBagConstraints();
        gridBagConstraints224.gridx = 1;
        gridBagConstraints224.gridy = 2;
        gridBagConstraints224.anchor = 17;
        jPanel91.add((Component)jRadioButton28, gridBagConstraints224);
        this.wpArea1To1RadioButton = jRadioButton27 = new JRadioButton();
        ((Component)jRadioButton27).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton27, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpArea1To1RadioButton.text"));
        jRadioButton27.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpArea1To1RadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints225 = new GridBagConstraints();
        gridBagConstraints225.gridx = 1;
        gridBagConstraints225.gridy = 3;
        gridBagConstraints225.anchor = 17;
        jPanel91.add((Component)jRadioButton27, gridBagConstraints225);
        this.wpGlobal1To1RadioButton = jRadioButton26 = new JRadioButton();
        ((Component)jRadioButton26).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton26, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpGlobal1To1RadioButton.text"));
        jRadioButton26.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpGlobal1To1RadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints226 = new GridBagConstraints();
        gridBagConstraints226.gridx = 1;
        gridBagConstraints226.gridy = 4;
        gridBagConstraints226.anchor = 17;
        jPanel91.add((Component)jRadioButton26, gridBagConstraints226);
        JPanel jPanel96 = new JPanel();
        jPanel96.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints227 = new GridBagConstraints();
        gridBagConstraints227.gridx = 2;
        gridBagConstraints227.gridy = 1;
        gridBagConstraints227.gridheight = 6;
        gridBagConstraints227.fill = 1;
        gridBagConstraints227.insets = new Insets(0, 0, 0, 80);
        jPanel91.add((Component)jPanel96, gridBagConstraints227);
        jPanel96.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpARPanel.title"), 0, 0, null, null));
        this.wpARNoneRadioButton = jRadioButton25 = new JRadioButton();
        ((Component)jRadioButton25).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton25, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpARNoneRadioButton.text"));
        jRadioButton25.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpARNoneRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints228 = new GridBagConstraints();
        gridBagConstraints228.gridx = 1;
        gridBagConstraints228.gridy = 0;
        gridBagConstraints228.anchor = 17;
        jPanel96.add((Component)jRadioButton25, gridBagConstraints228);
        JPanel jPanel97 = new JPanel();
        GridBagConstraints gridBagConstraints229 = new GridBagConstraints();
        gridBagConstraints229.gridx = 2;
        gridBagConstraints229.gridy = 0;
        gridBagConstraints229.fill = 2;
        jPanel96.add((Component)jPanel97, gridBagConstraints229);
        JPanel jPanel98 = new JPanel();
        GridBagConstraints gridBagConstraints230 = new GridBagConstraints();
        gridBagConstraints230.gridx = 1;
        gridBagConstraints230.gridy = 4;
        gridBagConstraints230.weighty = 0.1;
        gridBagConstraints230.fill = 3;
        jPanel96.add((Component)jPanel98, gridBagConstraints230);
        JPanel jPanel99 = new JPanel();
        GridBagConstraints gridBagConstraints231 = new GridBagConstraints();
        gridBagConstraints231.gridx = 0;
        gridBagConstraints231.gridy = 0;
        gridBagConstraints231.fill = 2;
        jPanel96.add((Component)jPanel99, gridBagConstraints231);
        this.wpARSimilarStrengthRadioButton = jRadioButton24 = new JRadioButton();
        ((Component)jRadioButton24).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton24, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpARSimilarStrengthRadioButton.text"));
        jRadioButton24.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpARSimilarStrengthRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints232 = new GridBagConstraints();
        gridBagConstraints232.gridx = 1;
        gridBagConstraints232.gridy = 1;
        gridBagConstraints232.anchor = 17;
        jPanel96.add((Component)jRadioButton24, gridBagConstraints232);
        this.wpARCatchEmAllModeRadioButton = jRadioButton23 = new JRadioButton();
        ((Component)jRadioButton23).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton23, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpARCatchEmAllModeRadioButton.text"));
        jRadioButton23.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpARCatchEmAllModeRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints233 = new GridBagConstraints();
        gridBagConstraints233.gridx = 1;
        gridBagConstraints233.gridy = 2;
        gridBagConstraints233.anchor = 17;
        jPanel96.add((Component)jRadioButton23, gridBagConstraints233);
        this.wpARTypeThemeAreasRadioButton = jRadioButton22 = new JRadioButton();
        ((Component)jRadioButton22).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton22, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpARTypeThemeAreasRadioButton.text"));
        jRadioButton22.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpARTypeThemeAreasRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints234 = new GridBagConstraints();
        gridBagConstraints234.gridx = 1;
        gridBagConstraints234.gridy = 3;
        gridBagConstraints234.anchor = 17;
        jPanel96.add((Component)jRadioButton22, gridBagConstraints234);
        this.wpUseTimeBasedEncountersCheckBox = jCheckBox50 = new JCheckBox();
        ((Component)jCheckBox50).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox50, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpUseTimeBasedEncountersCheckBox.text"));
        jCheckBox50.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpUseTimeBasedEncountersCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints235 = new GridBagConstraints();
        gridBagConstraints235.gridx = 3;
        gridBagConstraints235.gridy = 1;
        gridBagConstraints235.gridwidth = 2;
        gridBagConstraints235.weightx = 0.1;
        gridBagConstraints235.anchor = 17;
        jPanel91.add((Component)jCheckBox50, gridBagConstraints235);
        this.wpDontUseLegendariesCheckBox = jCheckBox49 = new JCheckBox();
        ((Component)jCheckBox49).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox49, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpDontUseLegendariesCheckBox.text"));
        GridBagConstraints gridBagConstraints236 = new GridBagConstraints();
        gridBagConstraints236.gridx = 3;
        gridBagConstraints236.gridy = 2;
        gridBagConstraints236.anchor = 17;
        jPanel91.add((Component)jCheckBox49, gridBagConstraints236);
        this.wpSetMinimumCatchRateCheckBox = jCheckBox48 = new JCheckBox();
        ((Component)jCheckBox48).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox48, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpSetMinimumCatchRateCheckBox.text"));
        jCheckBox48.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpSetMinimumCatchRateCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints237 = new GridBagConstraints();
        gridBagConstraints237.gridx = 3;
        gridBagConstraints237.gridy = 3;
        gridBagConstraints237.anchor = 17;
        jPanel91.add((Component)jCheckBox48, gridBagConstraints237);
        this.wpRandomizeHeldItemsCheckBox = jCheckBox47 = new JCheckBox();
        ((Component)jCheckBox47).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox47, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpRandomizeHeldItemsCheckBox.text"));
        jCheckBox47.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpRandomizeHeldItemsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints238 = new GridBagConstraints();
        gridBagConstraints238.gridx = 3;
        gridBagConstraints238.gridy = 4;
        gridBagConstraints238.anchor = 17;
        jPanel91.add((Component)jCheckBox47, gridBagConstraints238);
        this.wpBanBadItemsCheckBox = jCheckBox46 = new JCheckBox();
        ((Component)jCheckBox46).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox46, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpBanBadItemsCheckBox.text"));
        jCheckBox46.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpBanBadItemsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints239 = new GridBagConstraints();
        gridBagConstraints239.gridx = 3;
        gridBagConstraints239.gridy = 5;
        gridBagConstraints239.anchor = 17;
        jPanel91.add((Component)jCheckBox46, gridBagConstraints239);
        this.wpBalanceShakingGrassPokemonCheckBox = jCheckBox45 = new JCheckBox();
        ((Component)jCheckBox45).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox45, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpBalanceShakingGrassPokemonCheckBox.text"));
        jCheckBox45.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpBalanceShakingGrassPokemonCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints240 = new GridBagConstraints();
        gridBagConstraints240.gridx = 3;
        gridBagConstraints240.gridy = 6;
        gridBagConstraints240.gridwidth = 2;
        gridBagConstraints240.anchor = 17;
        jPanel91.add((Component)jCheckBox45, gridBagConstraints240);
        this.wpPercentageLevelModifierCheckBox = jCheckBox44 = new JCheckBox();
        ((Component)jCheckBox44).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox44, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpPercentageLevelModifierCheckBox.text"));
        jCheckBox44.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpPercentageLevelModifierCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints241 = new GridBagConstraints();
        gridBagConstraints241.gridx = 3;
        gridBagConstraints241.gridy = 7;
        gridBagConstraints241.gridwidth = 2;
        gridBagConstraints241.anchor = 17;
        jPanel91.add((Component)jCheckBox44, gridBagConstraints241);
        this.wpPercentageLevelModifierSlider = jSlider4 = new JSlider();
        ((Component)jSlider4).setEnabled(false);
        jSlider4.setMajorTickSpacing(10);
        jSlider4.setMaximum(50);
        jSlider4.setMinimum(-50);
        jSlider4.setMinorTickSpacing(2);
        jSlider4.setPaintLabels(true);
        jSlider4.setPaintTicks(true);
        jSlider4.setSnapToTicks(true);
        jSlider4.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpPercentageLevelModifierSlider.toolTipText"));
        jSlider4.setValue(0);
        GridBagConstraints gridBagConstraints242 = new GridBagConstraints();
        gridBagConstraints242.gridx = 3;
        gridBagConstraints242.gridy = 8;
        gridBagConstraints242.gridwidth = 2;
        gridBagConstraints242.anchor = 17;
        gridBagConstraints242.ipadx = 30;
        jPanel91.add((Component)jSlider4, gridBagConstraints242);
        this.wpSetMinimumCatchRateSlider = jSlider3 = new JSlider();
        ((Component)jSlider3).setEnabled(false);
        jSlider3.setMajorTickSpacing(1);
        jSlider3.setMaximum(5);
        jSlider3.setMinimum(1);
        jSlider3.setPaintLabels(true);
        jSlider3.setSnapToTicks(true);
        jSlider3.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpSetMinimumCatchRateSlider.toolTipText"));
        jSlider3.setValue(1);
        GridBagConstraints gridBagConstraints243 = new GridBagConstraints();
        gridBagConstraints243.gridx = 4;
        gridBagConstraints243.gridy = 3;
        gridBagConstraints243.gridheight = 2;
        gridBagConstraints243.anchor = 18;
        gridBagConstraints243.fill = 2;
        gridBagConstraints243.insets = new Insets(0, 10, 0, 0);
        jPanel91.add((Component)jSlider3, gridBagConstraints243);
        this.wpAllowAltFormesCheckBox = jCheckBox43 = new JCheckBox();
        ((Component)jCheckBox43).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox43, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpAllowAltFormesCheckBox.text"));
        jCheckBox43.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpAllowAltFormesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints244 = new GridBagConstraints();
        gridBagConstraints244.gridx = 3;
        gridBagConstraints244.gridy = 9;
        gridBagConstraints244.anchor = 17;
        jPanel91.add((Component)jCheckBox43, gridBagConstraints244);

        this.wpEvoStageLabel = new JLabel();
        this.wpEvoStageLabel.setEnabled(false);
        this.$$$loadLabelText$$$(this.wpEvoStageLabel, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpEvoStageLabel.text"));
        GridBagConstraints gbcWpEvoLbl = new GridBagConstraints();
        gbcWpEvoLbl.gridx = 1;
        gbcWpEvoLbl.gridy = 5;
        gbcWpEvoLbl.anchor = 17;
        gbcWpEvoLbl.insets = new Insets(6, 0, 2, 10);
        jPanel91.add(this.wpEvoStageLabel, gbcWpEvoLbl);

        this.wpEvoStageComboBox = new JComboBox<>();
        this.wpEvoStageComboBox.setEnabled(false);
        this.wpEvoStageComboBox.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpEvoStageComboBox.toolTipText"));
        GridBagConstraints gbcWpEvoCb = new GridBagConstraints();
        gbcWpEvoCb.gridx = 1;
        gbcWpEvoCb.gridy = 6;
        gbcWpEvoCb.anchor = 17;
        gbcWpEvoCb.insets = new Insets(0, 0, 0, 10);
        jPanel91.add(this.wpEvoStageComboBox, gbcWpEvoCb);

        this.wpKeepLegendariesSeparateCheckBox = new JCheckBox();
        this.wpKeepLegendariesSeparateCheckBox.setEnabled(false);
        this.$$$loadButtonText$$$(this.wpKeepLegendariesSeparateCheckBox, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpKeepLegendariesSeparateCheckBox.text"));
        this.wpKeepLegendariesSeparateCheckBox.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wpKeepLegendariesSeparateCheckBox.toolTipText"));
        GridBagConstraints gbcWpLegSep = new GridBagConstraints();
        gbcWpLegSep.gridx = 3;
        gbcWpLegSep.gridy = 10;
        gbcWpLegSep.gridwidth = 2;
        gbcWpLegSep.anchor = 17;
        jPanel91.add(this.wpKeepLegendariesSeparateCheckBox, gbcWpLegSep);
        JPanel jPanel100 = new JPanel();
        GridBagConstraints gridBagConstraints245 = new GridBagConstraints();
        gridBagConstraints245.gridx = 2;
        gridBagConstraints245.gridy = 1;
        gridBagConstraints245.fill = 2;
        jPanel90.add((Component)jPanel100, gridBagConstraints245);
        JPanel jPanel101 = new JPanel();
        GridBagConstraints gridBagConstraints246 = new GridBagConstraints();
        gridBagConstraints246.gridx = 1;
        gridBagConstraints246.gridy = 2;
        gridBagConstraints246.weighty = 0.1;
        gridBagConstraints246.fill = 3;
        jPanel90.add((Component)jPanel101, gridBagConstraints246);
        JPanel jPanel102 = new JPanel();
        GridBagConstraints gridBagConstraints247 = new GridBagConstraints();
        gridBagConstraints247.gridx = 0;
        gridBagConstraints247.gridy = 1;
        gridBagConstraints247.fill = 2;
        jPanel90.add((Component)jPanel102, gridBagConstraints247);
        JPanel jPanel103 = new JPanel();
        GridBagConstraints gridBagConstraints248 = new GridBagConstraints();
        gridBagConstraints248.gridx = 0;
        gridBagConstraints248.gridy = 0;
        gridBagConstraints248.fill = 3;
        jPanel90.add((Component)jPanel103, gridBagConstraints248);
        JPanel jPanel104 = new JPanel();
        jPanel104.setLayout(new GridBagLayout());
        ((Component)jPanel104).setEnabled(false);
        jTabbedPane.addTab(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmsHMsTutorsPanel.title"), null, jPanel104, null);
        JPanel jPanel105 = new JPanel();
        jPanel105.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints249 = new GridBagConstraints();
        gridBagConstraints249.gridx = 1;
        gridBagConstraints249.gridy = 1;
        gridBagConstraints249.weightx = 0.1;
        gridBagConstraints249.fill = 1;
        jPanel104.add((Component)jPanel105, gridBagConstraints249);
        jPanel105.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel105.getFont()), null));
        JPanel jPanel106 = new JPanel();
        jPanel106.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints250 = new GridBagConstraints();
        gridBagConstraints250.gridx = 1;
        gridBagConstraints250.gridy = 1;
        gridBagConstraints250.fill = 1;
        jPanel105.add((Component)jPanel106, gridBagConstraints250);
        jPanel106.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmMovesPanel.title"), 0, 0, null, null));
        this.tmUnchangedRadioButton = jRadioButton21 = new JRadioButton();
        ((Component)jRadioButton21).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton21, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmUnchangedRadioButton.text"));
        jRadioButton21.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints251 = new GridBagConstraints();
        gridBagConstraints251.gridx = 1;
        gridBagConstraints251.gridy = 1;
        gridBagConstraints251.anchor = 17;
        gridBagConstraints251.insets = new Insets(0, 0, 0, 70);
        jPanel106.add((Component)jRadioButton21, gridBagConstraints251);
        JPanel jPanel107 = new JPanel();
        GridBagConstraints gridBagConstraints252 = new GridBagConstraints();
        gridBagConstraints252.gridx = 1;
        gridBagConstraints252.gridy = 4;
        gridBagConstraints252.fill = 3;
        jPanel106.add((Component)jPanel107, gridBagConstraints252);
        JPanel jPanel108 = new JPanel();
        GridBagConstraints gridBagConstraints253 = new GridBagConstraints();
        gridBagConstraints253.gridx = 0;
        gridBagConstraints253.gridy = 1;
        gridBagConstraints253.fill = 2;
        jPanel106.add((Component)jPanel108, gridBagConstraints253);
        JPanel jPanel109 = new JPanel();
        GridBagConstraints gridBagConstraints254 = new GridBagConstraints();
        gridBagConstraints254.gridx = 0;
        gridBagConstraints254.gridy = 0;
        gridBagConstraints254.fill = 3;
        jPanel106.add((Component)jPanel109, gridBagConstraints254);
        this.tmRandomRadioButton = jRadioButton20 = new JRadioButton();
        ((Component)jRadioButton20).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton20, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmRandomRadioButton.text"));
        jRadioButton20.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmRandomRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints255 = new GridBagConstraints();
        gridBagConstraints255.gridx = 1;
        gridBagConstraints255.gridy = 2;
        gridBagConstraints255.anchor = 17;
        jPanel106.add((Component)jRadioButton20, gridBagConstraints255);
        this.tmNoGameBreakingMovesCheckBox = jCheckBox42 = new JCheckBox();
        ((Component)jCheckBox42).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox42, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmNoGameBreakingMovesCheckBox.text"));
        jCheckBox42.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmNoGameBreakingMovesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints256 = new GridBagConstraints();
        gridBagConstraints256.gridx = 1;
        gridBagConstraints256.gridy = 3;
        gridBagConstraints256.anchor = 18;
        jPanel106.add((Component)jCheckBox42, gridBagConstraints256);
        this.tmKeepFieldMoveTMsCheckBox = jCheckBox41 = new JCheckBox();
        ((Component)jCheckBox41).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox41, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmKeepFieldMoveTMsCheckBox.text"));
        jCheckBox41.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmKeepFieldMoveTMsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints257 = new GridBagConstraints();
        gridBagConstraints257.gridx = 2;
        gridBagConstraints257.gridy = 1;
        gridBagConstraints257.anchor = 17;
        jPanel106.add((Component)jCheckBox41, gridBagConstraints257);
        this.tmForceGoodDamagingCheckBox = jCheckBox40 = new JCheckBox();
        ((Component)jCheckBox40).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox40, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmForceGoodDamagingCheckBox.text"));
        jCheckBox40.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmForceGoodDamagingCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints258 = new GridBagConstraints();
        gridBagConstraints258.gridx = 2;
        gridBagConstraints258.gridy = 2;
        gridBagConstraints258.anchor = 17;
        jPanel106.add((Component)jCheckBox40, gridBagConstraints258);
        this.tmForceGoodDamagingSlider = jSlider2 = new JSlider();
        ((Component)jSlider2).setEnabled(false);
        jSlider2.setMajorTickSpacing(20);
        jSlider2.setMinorTickSpacing(5);
        jSlider2.setPaintLabels(true);
        jSlider2.setPaintTicks(true);
        jSlider2.setSnapToTicks(true);
        jSlider2.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmForceGoodDamagingSlider.toolTipText"));
        jSlider2.setValue(0);
        GridBagConstraints gridBagConstraints259 = new GridBagConstraints();
        gridBagConstraints259.gridx = 2;
        gridBagConstraints259.gridy = 3;
        gridBagConstraints259.anchor = 17;
        gridBagConstraints259.fill = 2;
        jPanel106.add((Component)jSlider2, gridBagConstraints259);
        JPanel jPanel110 = new JPanel();
        GridBagConstraints gridBagConstraints260 = new GridBagConstraints();
        gridBagConstraints260.gridx = 3;
        gridBagConstraints260.gridy = 1;
        gridBagConstraints260.weightx = 0.1;
        gridBagConstraints260.fill = 2;
        jPanel105.add((Component)jPanel110, gridBagConstraints260);
        JPanel jPanel111 = new JPanel();
        GridBagConstraints gridBagConstraints261 = new GridBagConstraints();
        gridBagConstraints261.gridx = 1;
        gridBagConstraints261.gridy = 2;
        gridBagConstraints261.fill = 3;
        jPanel105.add((Component)jPanel111, gridBagConstraints261);
        JPanel jPanel112 = new JPanel();
        GridBagConstraints gridBagConstraints262 = new GridBagConstraints();
        gridBagConstraints262.gridx = 0;
        gridBagConstraints262.gridy = 1;
        gridBagConstraints262.fill = 2;
        jPanel105.add((Component)jPanel112, gridBagConstraints262);
        JPanel jPanel113 = new JPanel();
        GridBagConstraints gridBagConstraints263 = new GridBagConstraints();
        gridBagConstraints263.gridx = 0;
        gridBagConstraints263.gridy = 0;
        gridBagConstraints263.fill = 3;
        jPanel105.add((Component)jPanel113, gridBagConstraints263);
        JPanel jPanel114 = new JPanel();
        jPanel114.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints264 = new GridBagConstraints();
        gridBagConstraints264.gridx = 2;
        gridBagConstraints264.gridy = 1;
        gridBagConstraints264.fill = 1;
        gridBagConstraints264.insets = new Insets(0, 20, 0, 0);
        jPanel105.add((Component)jPanel114, gridBagConstraints264);
        jPanel114.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.thcPanel.title"), 0, 0, null, null));
        this.thcUnchangedRadioButton = jRadioButton19 = new JRadioButton();
        ((Component)jRadioButton19).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton19, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.thcUnchangedRadioButton.text"));
        jRadioButton19.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.thcUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints265 = new GridBagConstraints();
        gridBagConstraints265.gridx = 1;
        gridBagConstraints265.gridy = 1;
        gridBagConstraints265.anchor = 17;
        jPanel114.add((Component)jRadioButton19, gridBagConstraints265);
        JPanel jPanel115 = new JPanel();
        GridBagConstraints gridBagConstraints266 = new GridBagConstraints();
        gridBagConstraints266.gridx = 1;
        gridBagConstraints266.gridy = 5;
        gridBagConstraints266.fill = 3;
        jPanel114.add((Component)jPanel115, gridBagConstraints266);
        JPanel jPanel116 = new JPanel();
        GridBagConstraints gridBagConstraints267 = new GridBagConstraints();
        gridBagConstraints267.gridx = 0;
        gridBagConstraints267.gridy = 1;
        gridBagConstraints267.fill = 2;
        jPanel114.add((Component)jPanel116, gridBagConstraints267);
        JPanel jPanel117 = new JPanel();
        GridBagConstraints gridBagConstraints268 = new GridBagConstraints();
        gridBagConstraints268.gridx = 0;
        gridBagConstraints268.gridy = 0;
        gridBagConstraints268.fill = 3;
        jPanel114.add((Component)jPanel117, gridBagConstraints268);
        this.thcRandomPreferSameTypeRadioButton = jRadioButton18 = new JRadioButton();
        ((Component)jRadioButton18).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton18, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.thcRandomPreferSameTypeRadioButton.text"));
        jRadioButton18.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.thcRandomPreferSameTypeRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints269 = new GridBagConstraints();
        gridBagConstraints269.gridx = 1;
        gridBagConstraints269.gridy = 2;
        gridBagConstraints269.anchor = 17;
        jPanel114.add((Component)jRadioButton18, gridBagConstraints269);
        this.thcRandomCompletelyRadioButton = jRadioButton17 = new JRadioButton();
        ((Component)jRadioButton17).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton17, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.thcRandomCompletelyRadioButton.text"));
        jRadioButton17.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.thcRandomCompletelyRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints270 = new GridBagConstraints();
        gridBagConstraints270.gridx = 1;
        gridBagConstraints270.gridy = 3;
        gridBagConstraints270.anchor = 17;
        jPanel114.add((Component)jRadioButton17, gridBagConstraints270);
        this.thcFullCompatibilityRadioButton = jRadioButton16 = new JRadioButton();
        ((Component)jRadioButton16).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton16, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.thcFullCompatibilityRadioButton.text"));
        jRadioButton16.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.thcFullCompatibilityRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints271 = new GridBagConstraints();
        gridBagConstraints271.gridx = 1;
        gridBagConstraints271.gridy = 4;
        gridBagConstraints271.anchor = 17;
        jPanel114.add((Component)jRadioButton16, gridBagConstraints271);
        this.tmFollowEvolutionsCheckBox = jCheckBox39 = new JCheckBox();
        ((Component)jCheckBox39).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox39, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmFollowEvolutionsCheckBox.text"));
        jCheckBox39.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmFollowEvolutionsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints272 = new GridBagConstraints();
        gridBagConstraints272.gridx = 2;
        gridBagConstraints272.gridy = 2;
        gridBagConstraints272.anchor = 17;
        jPanel114.add((Component)jCheckBox39, gridBagConstraints272);
        this.tmLevelupMoveSanityCheckBox = jCheckBox38 = new JCheckBox();
        ((Component)jCheckBox38).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox38, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmLevelupMoveSanityCheckBox.text"));
        jCheckBox38.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmLevelupMoveSanityCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints273 = new GridBagConstraints();
        gridBagConstraints273.gridx = 2;
        gridBagConstraints273.gridy = 1;
        gridBagConstraints273.anchor = 17;
        jPanel114.add((Component)jCheckBox38, gridBagConstraints273);
        this.tmFullHMCompatibilityCheckBox = jCheckBox37 = new JCheckBox();
        ((Component)jCheckBox37).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox37, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmFullHMCompatibilityCheckBox.text"));
        jCheckBox37.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.tmFullHMCompatibilityCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints274 = new GridBagConstraints();
        gridBagConstraints274.gridx = 2;
        gridBagConstraints274.gridy = 3;
        gridBagConstraints274.anchor = 17;
        jPanel114.add((Component)jCheckBox37, gridBagConstraints274);
        JPanel jPanel118 = new JPanel();
        GridBagConstraints gridBagConstraints275 = new GridBagConstraints();
        gridBagConstraints275.gridx = 2;
        gridBagConstraints275.gridy = 1;
        gridBagConstraints275.fill = 2;
        jPanel104.add((Component)jPanel118, gridBagConstraints275);
        JPanel jPanel119 = new JPanel();
        GridBagConstraints gridBagConstraints276 = new GridBagConstraints();
        gridBagConstraints276.gridx = 1;
        gridBagConstraints276.gridy = 3;
        gridBagConstraints276.weighty = 0.1;
        gridBagConstraints276.fill = 3;
        jPanel104.add((Component)jPanel119, gridBagConstraints276);
        JPanel jPanel120 = new JPanel();
        GridBagConstraints gridBagConstraints277 = new GridBagConstraints();
        gridBagConstraints277.gridx = 0;
        gridBagConstraints277.gridy = 1;
        gridBagConstraints277.fill = 2;
        jPanel104.add((Component)jPanel120, gridBagConstraints277);
        JPanel jPanel121 = new JPanel();
        GridBagConstraints gridBagConstraints278 = new GridBagConstraints();
        gridBagConstraints278.gridx = 0;
        gridBagConstraints278.gridy = 0;
        gridBagConstraints278.fill = 3;
        jPanel104.add((Component)jPanel121, gridBagConstraints278);
        this.moveTutorPanel = jPanel7 = new JPanel();
        jPanel7.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints279 = new GridBagConstraints();
        gridBagConstraints279.gridx = 1;
        gridBagConstraints279.gridy = 2;
        gridBagConstraints279.fill = 1;
        jPanel104.add((Component)jPanel7, gridBagConstraints279);
        jPanel7.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel7.getFont()), null));
        this.mtMovesPanel = jPanel6 = new JPanel();
        jPanel6.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints280 = new GridBagConstraints();
        gridBagConstraints280.gridx = 1;
        gridBagConstraints280.gridy = 1;
        gridBagConstraints280.fill = 1;
        jPanel7.add((Component)jPanel6, gridBagConstraints280);
        jPanel6.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtMovesPanel.title"), 0, 0, null, null));
        this.mtUnchangedRadioButton = jRadioButton15 = new JRadioButton();
        ((Component)jRadioButton15).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton15, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtUnchangedRadioButton.text"));
        jRadioButton15.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints281 = new GridBagConstraints();
        gridBagConstraints281.gridx = 1;
        gridBagConstraints281.gridy = 1;
        gridBagConstraints281.anchor = 17;
        gridBagConstraints281.insets = new Insets(0, 0, 0, 70);
        jPanel6.add((Component)jRadioButton15, gridBagConstraints281);
        JPanel jPanel122 = new JPanel();
        GridBagConstraints gridBagConstraints282 = new GridBagConstraints();
        gridBagConstraints282.gridx = 1;
        gridBagConstraints282.gridy = 4;
        gridBagConstraints282.fill = 3;
        jPanel6.add((Component)jPanel122, gridBagConstraints282);
        JPanel jPanel123 = new JPanel();
        GridBagConstraints gridBagConstraints283 = new GridBagConstraints();
        gridBagConstraints283.gridx = 0;
        gridBagConstraints283.gridy = 1;
        gridBagConstraints283.fill = 2;
        jPanel6.add((Component)jPanel123, gridBagConstraints283);
        JPanel jPanel124 = new JPanel();
        GridBagConstraints gridBagConstraints284 = new GridBagConstraints();
        gridBagConstraints284.gridx = 0;
        gridBagConstraints284.gridy = 0;
        gridBagConstraints284.fill = 3;
        jPanel6.add((Component)jPanel124, gridBagConstraints284);
        this.mtRandomRadioButton = jRadioButton14 = new JRadioButton();
        ((Component)jRadioButton14).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton14, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtRandomRadioButton.text"));
        jRadioButton14.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtRandomRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints285 = new GridBagConstraints();
        gridBagConstraints285.gridx = 1;
        gridBagConstraints285.gridy = 2;
        gridBagConstraints285.anchor = 17;
        jPanel6.add((Component)jRadioButton14, gridBagConstraints285);
        this.mtForceGoodDamagingSlider = jSlider = new JSlider();
        ((Component)jSlider).setEnabled(false);
        jSlider.setMajorTickSpacing(20);
        jSlider.setMinorTickSpacing(5);
        jSlider.setPaintLabels(true);
        jSlider.setPaintTicks(true);
        jSlider.setSnapToTicks(true);
        jSlider.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtForceGoodDamagingSlider.toolTipText"));
        jSlider.setValue(0);
        GridBagConstraints gridBagConstraints286 = new GridBagConstraints();
        gridBagConstraints286.gridx = 2;
        gridBagConstraints286.gridy = 3;
        gridBagConstraints286.anchor = 17;
        gridBagConstraints286.fill = 2;
        jPanel6.add((Component)jSlider, gridBagConstraints286);
        this.mtNoGameBreakingMovesCheckBox = jCheckBox36 = new JCheckBox();
        ((Component)jCheckBox36).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox36, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtNoGameBreakingMovesCheckBox.text"));
        jCheckBox36.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtNoGameBreakingMovesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints287 = new GridBagConstraints();
        gridBagConstraints287.gridx = 1;
        gridBagConstraints287.gridy = 3;
        gridBagConstraints287.anchor = 18;
        jPanel6.add((Component)jCheckBox36, gridBagConstraints287);
        this.mtKeepFieldMoveTutorsCheckBox = jCheckBox35 = new JCheckBox();
        ((Component)jCheckBox35).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox35, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtKeepFieldMoveTutorsCheckBox.text"));
        jCheckBox35.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtKeepFieldMoveTutorsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints288 = new GridBagConstraints();
        gridBagConstraints288.gridx = 2;
        gridBagConstraints288.gridy = 1;
        gridBagConstraints288.anchor = 17;
        jPanel6.add((Component)jCheckBox35, gridBagConstraints288);
        this.mtForceGoodDamagingCheckBox = jCheckBox34 = new JCheckBox();
        ((Component)jCheckBox34).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox34, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtForceGoodDamagingCheckBox.text"));
        jCheckBox34.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtForceGoodDamagingCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints289 = new GridBagConstraints();
        gridBagConstraints289.gridx = 2;
        gridBagConstraints289.gridy = 2;
        gridBagConstraints289.anchor = 17;
        jPanel6.add((Component)jCheckBox34, gridBagConstraints289);
        JPanel jPanel125 = new JPanel();
        GridBagConstraints gridBagConstraints290 = new GridBagConstraints();
        gridBagConstraints290.gridx = 3;
        gridBagConstraints290.gridy = 1;
        gridBagConstraints290.weightx = 0.1;
        gridBagConstraints290.fill = 2;
        jPanel7.add((Component)jPanel125, gridBagConstraints290);
        JPanel jPanel126 = new JPanel();
        GridBagConstraints gridBagConstraints291 = new GridBagConstraints();
        gridBagConstraints291.gridx = 1;
        gridBagConstraints291.gridy = 2;
        gridBagConstraints291.fill = 3;
        jPanel7.add((Component)jPanel126, gridBagConstraints291);
        JPanel jPanel127 = new JPanel();
        GridBagConstraints gridBagConstraints292 = new GridBagConstraints();
        gridBagConstraints292.gridx = 0;
        gridBagConstraints292.gridy = 1;
        gridBagConstraints292.fill = 2;
        jPanel7.add((Component)jPanel127, gridBagConstraints292);
        JPanel jPanel128 = new JPanel();
        GridBagConstraints gridBagConstraints293 = new GridBagConstraints();
        gridBagConstraints293.gridx = 0;
        gridBagConstraints293.gridy = 0;
        gridBagConstraints293.fill = 3;
        jPanel7.add((Component)jPanel128, gridBagConstraints293);
        this.mtCompatPanel = jPanel5 = new JPanel();
        jPanel5.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints294 = new GridBagConstraints();
        gridBagConstraints294.gridx = 2;
        gridBagConstraints294.gridy = 1;
        gridBagConstraints294.fill = 1;
        gridBagConstraints294.insets = new Insets(0, 20, 0, 0);
        jPanel7.add((Component)jPanel5, gridBagConstraints294);
        jPanel5.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtcPanel.title"), 0, 0, null, null));
        this.mtcUnchangedRadioButton = jRadioButton13 = new JRadioButton();
        ((Component)jRadioButton13).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton13, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtcUnchangedRadioButton.text"));
        jRadioButton13.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtcUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints295 = new GridBagConstraints();
        gridBagConstraints295.gridx = 1;
        gridBagConstraints295.gridy = 1;
        gridBagConstraints295.anchor = 17;
        jPanel5.add((Component)jRadioButton13, gridBagConstraints295);
        JPanel jPanel129 = new JPanel();
        GridBagConstraints gridBagConstraints296 = new GridBagConstraints();
        gridBagConstraints296.gridx = 1;
        gridBagConstraints296.gridy = 5;
        gridBagConstraints296.fill = 3;
        jPanel5.add((Component)jPanel129, gridBagConstraints296);
        JPanel jPanel130 = new JPanel();
        GridBagConstraints gridBagConstraints297 = new GridBagConstraints();
        gridBagConstraints297.gridx = 0;
        gridBagConstraints297.gridy = 1;
        gridBagConstraints297.fill = 2;
        jPanel5.add((Component)jPanel130, gridBagConstraints297);
        JPanel jPanel131 = new JPanel();
        GridBagConstraints gridBagConstraints298 = new GridBagConstraints();
        gridBagConstraints298.gridx = 0;
        gridBagConstraints298.gridy = 0;
        gridBagConstraints298.fill = 3;
        jPanel5.add((Component)jPanel131, gridBagConstraints298);
        this.mtcRandomPreferSameTypeRadioButton = jRadioButton12 = new JRadioButton();
        ((Component)jRadioButton12).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton12, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtcRandomPreferSameTypeRadioButton.text"));
        jRadioButton12.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtcRandomPreferSameTypeRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints299 = new GridBagConstraints();
        gridBagConstraints299.gridx = 1;
        gridBagConstraints299.gridy = 2;
        gridBagConstraints299.anchor = 17;
        jPanel5.add((Component)jRadioButton12, gridBagConstraints299);
        this.mtcRandomCompletelyRadioButton = jRadioButton11 = new JRadioButton();
        ((Component)jRadioButton11).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton11, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtcRandomCompletelyRadioButton.text"));
        jRadioButton11.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtcRandomCompletelyRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints300 = new GridBagConstraints();
        gridBagConstraints300.gridx = 1;
        gridBagConstraints300.gridy = 3;
        gridBagConstraints300.anchor = 17;
        jPanel5.add((Component)jRadioButton11, gridBagConstraints300);
        this.mtcFullCompatibilityRadioButton = jRadioButton10 = new JRadioButton();
        ((Component)jRadioButton10).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton10, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtcFullCompatibilityRadioButton.text"));
        jRadioButton10.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtcFullCompatibilityRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints301 = new GridBagConstraints();
        gridBagConstraints301.gridx = 1;
        gridBagConstraints301.gridy = 4;
        gridBagConstraints301.anchor = 17;
        jPanel5.add((Component)jRadioButton10, gridBagConstraints301);
        this.mtFollowEvolutionsCheckBox = jCheckBox33 = new JCheckBox();
        ((Component)jCheckBox33).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox33, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtFollowEvolutionsCheckBox.text"));
        jCheckBox33.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtFollowEvolutionsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints302 = new GridBagConstraints();
        gridBagConstraints302.gridx = 2;
        gridBagConstraints302.gridy = 2;
        gridBagConstraints302.anchor = 17;
        jPanel5.add((Component)jCheckBox33, gridBagConstraints302);
        this.mtLevelupMoveSanityCheckBox = jCheckBox32 = new JCheckBox();
        ((Component)jCheckBox32).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox32, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtLevelupMoveSanityCheckBox.text"));
        jCheckBox32.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtLevelupMoveSanityCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints303 = new GridBagConstraints();
        gridBagConstraints303.gridx = 2;
        gridBagConstraints303.gridy = 1;
        gridBagConstraints303.anchor = 17;
        jPanel5.add((Component)jCheckBox32, gridBagConstraints303);
        this.mtNoExistLabel = jLabel6 = new JLabel();
        ((Component)jLabel6).setEnabled(true);
        this.$$$loadLabelText$$$(jLabel6, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.mtNoExistLabel.text"));
        GridBagConstraints gridBagConstraints304 = new GridBagConstraints();
        gridBagConstraints304.gridx = 1;
        gridBagConstraints304.gridy = 0;
        gridBagConstraints304.anchor = 17;
        jPanel7.add((Component)jLabel6, gridBagConstraints304);
        JPanel jPanel132 = new JPanel();
        jPanel132.setLayout(new GridBagLayout());
        ((Component)jPanel132).setEnabled(false);
        jTabbedPane.addTab(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.itemsPanel.title"), null, jPanel132, null);
        JPanel jPanel133 = new JPanel();
        jPanel133.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints305 = new GridBagConstraints();
        gridBagConstraints305.gridx = 1;
        gridBagConstraints305.gridy = 1;
        gridBagConstraints305.weightx = 0.1;
        gridBagConstraints305.fill = 1;
        jPanel132.add((Component)jPanel133, gridBagConstraints305);
        jPanel133.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.fiPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel133.getFont()), null));
        this.fiUnchangedRadioButton = jRadioButton9 = new JRadioButton();
        ((Component)jRadioButton9).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton9, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.fiUnchangedRadioButton.text"));
        jRadioButton9.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.fiUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints306 = new GridBagConstraints();
        gridBagConstraints306.gridx = 1;
        gridBagConstraints306.gridy = 1;
        gridBagConstraints306.anchor = 17;
        gridBagConstraints306.insets = new Insets(0, 0, 0, 140);
        jPanel133.add((Component)jRadioButton9, gridBagConstraints306);
        JPanel jPanel134 = new JPanel();
        GridBagConstraints gridBagConstraints307 = new GridBagConstraints();
        gridBagConstraints307.gridx = 3;
        gridBagConstraints307.gridy = 1;
        gridBagConstraints307.weightx = 0.1;
        gridBagConstraints307.fill = 2;
        jPanel133.add((Component)jPanel134, gridBagConstraints307);
        JPanel jPanel135 = new JPanel();
        GridBagConstraints gridBagConstraints308 = new GridBagConstraints();
        gridBagConstraints308.gridx = 1;
        gridBagConstraints308.gridy = 5;
        gridBagConstraints308.fill = 3;
        jPanel133.add((Component)jPanel135, gridBagConstraints308);
        JPanel jPanel136 = new JPanel();
        GridBagConstraints gridBagConstraints309 = new GridBagConstraints();
        gridBagConstraints309.gridx = 0;
        gridBagConstraints309.gridy = 1;
        gridBagConstraints309.fill = 2;
        jPanel133.add((Component)jPanel136, gridBagConstraints309);
        JPanel jPanel137 = new JPanel();
        GridBagConstraints gridBagConstraints310 = new GridBagConstraints();
        gridBagConstraints310.gridx = 0;
        gridBagConstraints310.gridy = 0;
        gridBagConstraints310.fill = 3;
        jPanel133.add((Component)jPanel137, gridBagConstraints310);
        this.fiShuffleRadioButton = jRadioButton8 = new JRadioButton();
        ((Component)jRadioButton8).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton8, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.fiShuffleRadioButton.text"));
        jRadioButton8.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.fiShuffleRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints311 = new GridBagConstraints();
        gridBagConstraints311.gridx = 1;
        gridBagConstraints311.gridy = 2;
        gridBagConstraints311.anchor = 17;
        jPanel133.add((Component)jRadioButton8, gridBagConstraints311);
        this.fiRandomRadioButton = jRadioButton7 = new JRadioButton();
        ((Component)jRadioButton7).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton7, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.fiRandomRadioButton.text"));
        jRadioButton7.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.fiRandomRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints312 = new GridBagConstraints();
        gridBagConstraints312.gridx = 1;
        gridBagConstraints312.gridy = 3;
        gridBagConstraints312.anchor = 17;
        jPanel133.add((Component)jRadioButton7, gridBagConstraints312);
        this.fiRandomEvenDistributionRadioButton = jRadioButton6 = new JRadioButton();
        ((Component)jRadioButton6).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton6, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.fiRandomEvenDistributionRadioButton.text"));
        jRadioButton6.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.fiRandomEvenDistributionRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints313 = new GridBagConstraints();
        gridBagConstraints313.gridx = 1;
        gridBagConstraints313.gridy = 4;
        gridBagConstraints313.anchor = 17;
        jPanel133.add((Component)jRadioButton6, gridBagConstraints313);
        this.fiBanBadItemsCheckBox = jCheckBox31 = new JCheckBox();
        ((Component)jCheckBox31).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox31, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.fiBanBadItemsCheckBox.text"));
        jCheckBox31.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.fiBanBadItemsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints314 = new GridBagConstraints();
        gridBagConstraints314.gridx = 2;
        gridBagConstraints314.gridy = 4;
        gridBagConstraints314.anchor = 17;
        jPanel133.add((Component)jCheckBox31, gridBagConstraints314);
        JPanel jPanel138 = new JPanel();
        GridBagConstraints gridBagConstraints315 = new GridBagConstraints();
        gridBagConstraints315.gridx = 2;
        gridBagConstraints315.gridy = 1;
        gridBagConstraints315.fill = 2;
        jPanel132.add((Component)jPanel138, gridBagConstraints315);
        JPanel jPanel139 = new JPanel();
        GridBagConstraints gridBagConstraints316 = new GridBagConstraints();
        gridBagConstraints316.gridx = 1;
        gridBagConstraints316.gridy = 4;
        gridBagConstraints316.weighty = 0.1;
        gridBagConstraints316.fill = 3;
        jPanel132.add((Component)jPanel139, gridBagConstraints316);
        JPanel jPanel140 = new JPanel();
        GridBagConstraints gridBagConstraints317 = new GridBagConstraints();
        gridBagConstraints317.gridx = 0;
        gridBagConstraints317.gridy = 1;
        gridBagConstraints317.fill = 2;
        jPanel132.add((Component)jPanel140, gridBagConstraints317);
        JPanel jPanel141 = new JPanel();
        GridBagConstraints gridBagConstraints318 = new GridBagConstraints();
        gridBagConstraints318.gridx = 0;
        gridBagConstraints318.gridy = 0;
        gridBagConstraints318.fill = 3;
        jPanel132.add((Component)jPanel141, gridBagConstraints318);
        this.shopItemsPanel = jPanel4 = new JPanel();
        jPanel4.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints319 = new GridBagConstraints();
        gridBagConstraints319.gridx = 1;
        gridBagConstraints319.gridy = 2;
        gridBagConstraints319.fill = 1;
        jPanel132.add((Component)jPanel4, gridBagConstraints319);
        jPanel4.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel4.getFont()), null));
        this.shUnchangedRadioButton = jRadioButton5 = new JRadioButton();
        ((Component)jRadioButton5).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton5, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shUnchangedRadioButton.text"));
        jRadioButton5.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints320 = new GridBagConstraints();
        gridBagConstraints320.gridx = 1;
        gridBagConstraints320.gridy = 1;
        gridBagConstraints320.anchor = 17;
        gridBagConstraints320.insets = new Insets(0, 0, 0, 140);
        jPanel4.add((Component)jRadioButton5, gridBagConstraints320);
        JPanel jPanel142 = new JPanel();
        GridBagConstraints gridBagConstraints321 = new GridBagConstraints();
        gridBagConstraints321.gridx = 3;
        gridBagConstraints321.gridy = 1;
        gridBagConstraints321.weightx = 0.1;
        gridBagConstraints321.fill = 2;
        jPanel4.add((Component)jPanel142, gridBagConstraints321);
        JPanel jPanel143 = new JPanel();
        GridBagConstraints gridBagConstraints322 = new GridBagConstraints();
        gridBagConstraints322.gridx = 1;
        gridBagConstraints322.gridy = 8;
        gridBagConstraints322.fill = 3;
        jPanel4.add((Component)jPanel143, gridBagConstraints322);
        JPanel jPanel144 = new JPanel();
        GridBagConstraints gridBagConstraints323 = new GridBagConstraints();
        gridBagConstraints323.gridx = 0;
        gridBagConstraints323.gridy = 1;
        gridBagConstraints323.fill = 2;
        jPanel4.add((Component)jPanel144, gridBagConstraints323);
        JPanel jPanel145 = new JPanel();
        GridBagConstraints gridBagConstraints324 = new GridBagConstraints();
        gridBagConstraints324.gridx = 0;
        gridBagConstraints324.gridy = 0;
        gridBagConstraints324.fill = 3;
        jPanel4.add((Component)jPanel145, gridBagConstraints324);
        this.shShuffleRadioButton = jRadioButton4 = new JRadioButton();
        ((Component)jRadioButton4).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton4, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shShuffleRadioButton.text"));
        jRadioButton4.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shShuffleRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints325 = new GridBagConstraints();
        gridBagConstraints325.gridx = 1;
        gridBagConstraints325.gridy = 2;
        gridBagConstraints325.anchor = 17;
        jPanel4.add((Component)jRadioButton4, gridBagConstraints325);
        this.shRandomRadioButton = jRadioButton3 = new JRadioButton();
        ((Component)jRadioButton3).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton3, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shRandomRadioButton.text"));
        jRadioButton3.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shRandomRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints326 = new GridBagConstraints();
        gridBagConstraints326.gridx = 1;
        gridBagConstraints326.gridy = 3;
        gridBagConstraints326.anchor = 17;
        jPanel4.add((Component)jRadioButton3, gridBagConstraints326);
        this.shBanOverpoweredShopItemsCheckBox = jCheckBox30 = new JCheckBox();
        ((Component)jCheckBox30).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox30, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shBanOverpoweredShopItemsCheckBox.text"));
        jCheckBox30.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shBanOverpoweredShopItemsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints327 = new GridBagConstraints();
        gridBagConstraints327.gridx = 2;
        gridBagConstraints327.gridy = 3;
        gridBagConstraints327.anchor = 17;
        jPanel4.add((Component)jCheckBox30, gridBagConstraints327);
        this.shBanBadItemsCheckBox = jCheckBox29 = new JCheckBox();
        ((Component)jCheckBox29).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox29, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shBanBadItemsCheckBox.text"));
        jCheckBox29.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shBanBadItemsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints328 = new GridBagConstraints();
        gridBagConstraints328.gridx = 2;
        gridBagConstraints328.gridy = 1;
        gridBagConstraints328.anchor = 17;
        jPanel4.add((Component)jCheckBox29, gridBagConstraints328);
        this.shBanRegularShopItemsCheckBox = jCheckBox28 = new JCheckBox();
        ((Component)jCheckBox28).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox28, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shBanRegularShopItemsCheckBox.text"));
        jCheckBox28.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shBanRegularShopItemsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints329 = new GridBagConstraints();
        gridBagConstraints329.gridx = 2;
        gridBagConstraints329.gridy = 2;
        gridBagConstraints329.anchor = 17;
        jPanel4.add((Component)jCheckBox28, gridBagConstraints329);
        this.shBalanceShopItemPricesCheckBox = jCheckBox27 = new JCheckBox();
        ((Component)jCheckBox27).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox27, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shBalanceShopItemPricesCheckBox.text"));
        jCheckBox27.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shBalanceShopItemPricesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints330 = new GridBagConstraints();
        gridBagConstraints330.gridx = 2;
        gridBagConstraints330.gridy = 4;
        gridBagConstraints330.anchor = 17;
        jPanel4.add((Component)jCheckBox27, gridBagConstraints330);
        this.shGuaranteeEvolutionItemsCheckBox = jCheckBox26 = new JCheckBox();
        ((Component)jCheckBox26).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox26, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shGuaranteeEvolutionItemsCheckBox.text"));
        jCheckBox26.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shGuaranteeEvolutionItemsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints331 = new GridBagConstraints();
        gridBagConstraints331.gridx = 2;
        gridBagConstraints331.gridy = 5;
        gridBagConstraints331.anchor = 17;
        jPanel4.add((Component)jCheckBox26, gridBagConstraints331);
        this.shGuaranteeXItemsCheckBox = jCheckBox25 = new JCheckBox();
        ((Component)jCheckBox25).setEnabled(false);
        jCheckBox25.setSelected(false);
        this.$$$loadButtonText$$$(jCheckBox25, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shGuaranteeXItemsCheckbox.text"));
        jCheckBox25.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shGuaranteeXItemsCheckbox.tooltipText"));
        GridBagConstraints gridBagConstraints332 = new GridBagConstraints();
        gridBagConstraints332.gridx = 2;
        gridBagConstraints332.gridy = 6;
        gridBagConstraints332.anchor = 17;
        jPanel4.add((Component)jCheckBox25, gridBagConstraints332);

        this.shGuaranteeTMItemsCheckBox = new JCheckBox();
        this.shGuaranteeTMItemsCheckBox.setEnabled(false);
        this.shGuaranteeTMItemsCheckBox.setSelected(false);
        this.$$$loadButtonText$$$(this.shGuaranteeTMItemsCheckBox, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shGuaranteeTMItemsCheckBox.text"));
        this.shGuaranteeTMItemsCheckBox.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.shGuaranteeTMItemsCheckBox.toolTipText"));
        GridBagConstraints gbcShTm = new GridBagConstraints();
        gbcShTm.gridx = 2;
        gbcShTm.gridy = 7;
        gbcShTm.anchor = 17;
        jPanel4.add(this.shGuaranteeTMItemsCheckBox, gbcShTm);
        this.pickupItemsPanel = jPanel3 = new JPanel();
        jPanel3.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints333 = new GridBagConstraints();
        gridBagConstraints333.gridx = 1;
        gridBagConstraints333.gridy = 3;
        gridBagConstraints333.fill = 1;
        jPanel132.add((Component)jPanel3, gridBagConstraints333);
        jPanel3.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.puPanel.title"), 0, 0, this.$$$getFont$$$(null, 1, -1, jPanel3.getFont()), null));
        this.puUnchangedRadioButton = jRadioButton2 = new JRadioButton();
        ((Component)jRadioButton2).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton2, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.puUnchangedRadioButton.text"));
        jRadioButton2.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.puUnchangedRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints334 = new GridBagConstraints();
        gridBagConstraints334.gridx = 1;
        gridBagConstraints334.gridy = 1;
        gridBagConstraints334.anchor = 17;
        gridBagConstraints334.insets = new Insets(0, 0, 0, 140);
        jPanel3.add((Component)jRadioButton2, gridBagConstraints334);
        JPanel jPanel146 = new JPanel();
        GridBagConstraints gridBagConstraints335 = new GridBagConstraints();
        gridBagConstraints335.gridx = 3;
        gridBagConstraints335.gridy = 1;
        gridBagConstraints335.weightx = 0.1;
        gridBagConstraints335.fill = 2;
        jPanel3.add((Component)jPanel146, gridBagConstraints335);
        JPanel jPanel147 = new JPanel();
        GridBagConstraints gridBagConstraints336 = new GridBagConstraints();
        gridBagConstraints336.gridx = 1;
        gridBagConstraints336.gridy = 3;
        gridBagConstraints336.fill = 3;
        jPanel3.add((Component)jPanel147, gridBagConstraints336);
        JPanel jPanel148 = new JPanel();
        GridBagConstraints gridBagConstraints337 = new GridBagConstraints();
        gridBagConstraints337.gridx = 0;
        gridBagConstraints337.gridy = 1;
        gridBagConstraints337.fill = 2;
        jPanel3.add((Component)jPanel148, gridBagConstraints337);
        JPanel jPanel149 = new JPanel();
        GridBagConstraints gridBagConstraints338 = new GridBagConstraints();
        gridBagConstraints338.gridx = 0;
        gridBagConstraints338.gridy = 0;
        gridBagConstraints338.fill = 3;
        jPanel3.add((Component)jPanel149, gridBagConstraints338);
        this.puRandomRadioButton = jRadioButton = new JRadioButton();
        ((Component)jRadioButton).setEnabled(false);
        this.$$$loadButtonText$$$(jRadioButton, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.puRandomRadioButton.text"));
        jRadioButton.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.puRandomRadioButton.toolTipText"));
        GridBagConstraints gridBagConstraints339 = new GridBagConstraints();
        gridBagConstraints339.gridx = 1;
        gridBagConstraints339.gridy = 2;
        gridBagConstraints339.anchor = 17;
        jPanel3.add((Component)jRadioButton, gridBagConstraints339);
        this.puBanBadItemsCheckBox = jCheckBox24 = new JCheckBox();
        ((Component)jCheckBox24).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox24, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.puBanBadItemsCheckBox.text"));
        jCheckBox24.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.puBanBadItemsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints340 = new GridBagConstraints();
        gridBagConstraints340.gridx = 2;
        gridBagConstraints340.gridy = 1;
        gridBagConstraints340.anchor = 17;
        jPanel3.add((Component)jCheckBox24, gridBagConstraints340);
        this.baseTweaksPanel = jPanel2 = new JPanel();
        jPanel2.setLayout(new GridBagLayout());
        ((Component)jPanel2).setEnabled(false);
        jTabbedPane.addTab(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscTweaksPanel.title"), null, jPanel2, null);
        this.miscTweaksPanel = jPanel = new JPanel();
        jPanel.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints341 = new GridBagConstraints();
        gridBagConstraints341.gridx = 1;
        gridBagConstraints341.gridy = 1;
        gridBagConstraints341.weightx = 0.1;
        gridBagConstraints341.weighty = 0.1;
        gridBagConstraints341.fill = 1;
        jPanel2.add((Component)jPanel, gridBagConstraints341);
        jPanel.setBorder(BorderFactory.createTitledBorder(null, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscPanel.title"), 0, 0, this.$$$getFont$$$(null, -1, -1, jPanel.getFont()), null));
        this.miscBWExpPatchCheckBox = jCheckBox23 = new JCheckBox();
        ((Component)jCheckBox23).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox23, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscBWExpPatchCheckBox.text"));
        jCheckBox23.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscBWExpPatchCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints342 = new GridBagConstraints();
        gridBagConstraints342.gridx = 1;
        gridBagConstraints342.gridy = 1;
        gridBagConstraints342.anchor = 17;
        jPanel.add((Component)jCheckBox23, gridBagConstraints342);
        JPanel jPanel150 = new JPanel();
        GridBagConstraints gridBagConstraints343 = new GridBagConstraints();
        gridBagConstraints343.gridx = 5;
        gridBagConstraints343.gridy = 1;
        gridBagConstraints343.weightx = 0.1;
        gridBagConstraints343.fill = 2;
        jPanel.add((Component)jPanel150, gridBagConstraints343);
        JPanel jPanel151 = new JPanel();
        GridBagConstraints gridBagConstraints344 = new GridBagConstraints();
        gridBagConstraints344.gridx = 1;
        gridBagConstraints344.gridy = 7;
        gridBagConstraints344.weighty = 0.1;
        gridBagConstraints344.fill = 3;
        jPanel.add((Component)jPanel151, gridBagConstraints344);
        JPanel jPanel152 = new JPanel();
        GridBagConstraints gridBagConstraints345 = new GridBagConstraints();
        gridBagConstraints345.gridx = 0;
        gridBagConstraints345.gridy = 1;
        gridBagConstraints345.fill = 2;
        jPanel.add((Component)jPanel152, gridBagConstraints345);
        this.miscNerfXAccuracyCheckBox = jCheckBox22 = new JCheckBox();
        ((Component)jCheckBox22).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox22, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscNerfXAccuracyCheckBox.text"));
        jCheckBox22.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscNerfXAccuracyCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints346 = new GridBagConstraints();
        gridBagConstraints346.gridx = 2;
        gridBagConstraints346.gridy = 1;
        gridBagConstraints346.anchor = 17;
        jPanel.add((Component)jCheckBox22, gridBagConstraints346);
        this.miscFixCritRateCheckBox = jCheckBox21 = new JCheckBox();
        ((Component)jCheckBox21).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox21, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscFixCritRateCheckBox.text"));
        jCheckBox21.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscFixCritRateCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints347 = new GridBagConstraints();
        gridBagConstraints347.gridx = 3;
        gridBagConstraints347.gridy = 1;
        gridBagConstraints347.anchor = 17;
        jPanel.add((Component)jCheckBox21, gridBagConstraints347);
        this.miscFastestTextCheckBox = jCheckBox20 = new JCheckBox();
        ((Component)jCheckBox20).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox20, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscFastestTextCheckBox.text"));
        jCheckBox20.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscFastestTextCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints348 = new GridBagConstraints();
        gridBagConstraints348.gridx = 4;
        gridBagConstraints348.gridy = 1;
        gridBagConstraints348.anchor = 17;
        jPanel.add((Component)jCheckBox20, gridBagConstraints348);
        this.miscRunningShoesIndoorsCheckBox = jCheckBox19 = new JCheckBox();
        ((Component)jCheckBox19).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox19, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscRunningShoesIndoorsCheckBox.text"));
        jCheckBox19.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscRunningShoesIndoorsCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints349 = new GridBagConstraints();
        gridBagConstraints349.gridx = 1;
        gridBagConstraints349.gridy = 2;
        gridBagConstraints349.anchor = 17;
        jPanel.add((Component)jCheckBox19, gridBagConstraints349);
        this.miscRandomizePCPotionCheckBox = jCheckBox18 = new JCheckBox();
        ((Component)jCheckBox18).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox18, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscRandomizePCPotionCheckBox.text"));
        jCheckBox18.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscRandomizePCPotionCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints350 = new GridBagConstraints();
        gridBagConstraints350.gridx = 2;
        gridBagConstraints350.gridy = 2;
        gridBagConstraints350.anchor = 17;
        jPanel.add((Component)jCheckBox18, gridBagConstraints350);
        this.miscAllowPikachuEvolutionCheckBox = jCheckBox17 = new JCheckBox();
        ((Component)jCheckBox17).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox17, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscAllowPikachuEvolutionCheckBox.text"));
        jCheckBox17.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscAllowPikachuEvolutionCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints351 = new GridBagConstraints();
        gridBagConstraints351.gridx = 3;
        gridBagConstraints351.gridy = 2;
        gridBagConstraints351.anchor = 17;
        jPanel.add((Component)jCheckBox17, gridBagConstraints351);
        this.miscGiveNationalDexAtCheckBox = jCheckBox16 = new JCheckBox();
        ((Component)jCheckBox16).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox16, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscGiveNationalDexAtCheckBox.text"));
        jCheckBox16.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscGiveNationalDexAtCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints352 = new GridBagConstraints();
        gridBagConstraints352.gridx = 4;
        gridBagConstraints352.gridy = 2;
        gridBagConstraints352.anchor = 17;
        jPanel.add((Component)jCheckBox16, gridBagConstraints352);
        this.miscUpdateTypeEffectivenessCheckBox = jCheckBox15 = new JCheckBox();
        ((Component)jCheckBox15).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox15, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscUpdateTypeEffectivenessCheckBox.text"));
        jCheckBox15.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscUpdateTypeEffectivenessCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints353 = new GridBagConstraints();
        gridBagConstraints353.gridx = 1;
        gridBagConstraints353.gridy = 3;
        gridBagConstraints353.anchor = 17;
        jPanel.add((Component)jCheckBox15, gridBagConstraints353);
        this.miscLowerCasePokemonNamesCheckBox = jCheckBox14 = new JCheckBox();
        ((Component)jCheckBox14).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox14, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscLowerCasePokemonNamesCheckBox.text"));
        jCheckBox14.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscLowerCasePokemonNamesCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints354 = new GridBagConstraints();
        gridBagConstraints354.gridx = 3;
        gridBagConstraints354.gridy = 3;
        gridBagConstraints354.anchor = 17;
        jPanel.add((Component)jCheckBox14, gridBagConstraints354);
        this.miscRandomizeCatchingTutorialCheckBox = jCheckBox13 = new JCheckBox();
        ((Component)jCheckBox13).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox13, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscRandomizeCatchingTutorialCheckBox.text"));
        jCheckBox13.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscRandomizeCatchingTutorialCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints355 = new GridBagConstraints();
        gridBagConstraints355.gridx = 4;
        gridBagConstraints355.gridy = 3;
        gridBagConstraints355.anchor = 17;
        jPanel.add((Component)jCheckBox13, gridBagConstraints355);
        this.miscBanLuckyEggCheckBox = jCheckBox12 = new JCheckBox();
        ((Component)jCheckBox12).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox12, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscBanLuckyEggCheckBox.text"));
        jCheckBox12.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscBanLuckyEggCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints356 = new GridBagConstraints();
        gridBagConstraints356.gridx = 1;
        gridBagConstraints356.gridy = 4;
        gridBagConstraints356.anchor = 17;
        jPanel.add((Component)jCheckBox12, gridBagConstraints356);
        this.miscNoFreeLuckyEggCheckBox = jCheckBox11 = new JCheckBox();
        ((Component)jCheckBox11).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox11, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscNoFreeLuckyEggCheckBox.text"));
        jCheckBox11.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscNoFreeLuckyEggCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints357 = new GridBagConstraints();
        gridBagConstraints357.gridx = 2;
        gridBagConstraints357.gridy = 4;
        gridBagConstraints357.anchor = 17;
        jPanel.add((Component)jCheckBox11, gridBagConstraints357);
        this.miscBanBigMoneyManiacCheckBox = jCheckBox10 = new JCheckBox();
        ((Component)jCheckBox10).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox10, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscBanBigMoneyManiacCheckBox.text"));
        jCheckBox10.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscBanBigMoneyManiacCheckBox.toolTipText"));
        GridBagConstraints gridBagConstraints358 = new GridBagConstraints();
        gridBagConstraints358.gridx = 3;
        gridBagConstraints358.gridy = 4;
        gridBagConstraints358.anchor = 17;
        jPanel.add((Component)jCheckBox10, gridBagConstraints358);
        this.mtNoneAvailableLabel = jLabel5 = new JLabel();
        this.$$$loadLabelText$$$(jLabel5, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.miscNoneAvailableLabel.text"));
        GridBagConstraints gridBagConstraints359 = new GridBagConstraints();
        gridBagConstraints359.gridx = 1;
        gridBagConstraints359.gridy = 0;
        gridBagConstraints359.gridwidth = 2;
        gridBagConstraints359.anchor = 17;
        jPanel.add((Component)jLabel5, gridBagConstraints359);
        this.miscSOSBattlesCheckBox = jCheckBox9 = new JCheckBox();
        ((Component)jCheckBox9).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox9, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.sosBattles.name"));
        jCheckBox9.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.sosBattles.toolTipText"));
        GridBagConstraints gridBagConstraints360 = new GridBagConstraints();
        gridBagConstraints360.gridx = 4;
        gridBagConstraints360.gridy = 4;
        gridBagConstraints360.anchor = 17;
        jPanel.add((Component)jCheckBox9, gridBagConstraints360);
        this.miscBalanceStaticLevelsCheckBox = jCheckBox8 = new JCheckBox();
        ((Component)jCheckBox8).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox8, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.balanceStaticLevels.name"));
        jCheckBox8.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.balanceStaticLevels.toolTipText"));
        GridBagConstraints gridBagConstraints361 = new GridBagConstraints();
        gridBagConstraints361.gridx = 1;
        gridBagConstraints361.gridy = 5;
        gridBagConstraints361.anchor = 17;
        jPanel.add((Component)jCheckBox8, gridBagConstraints361);
        this.miscRetainAltFormesCheckBox = jCheckBox7 = new JCheckBox();
        ((Component)jCheckBox7).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox7, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.retainAltFormes.name"));
        jCheckBox7.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.retainAltFormes.toolTipText"));
        GridBagConstraints gridBagConstraints362 = new GridBagConstraints();
        gridBagConstraints362.gridx = 2;
        gridBagConstraints362.gridy = 5;
        gridBagConstraints362.anchor = 17;
        jPanel.add((Component)jCheckBox7, gridBagConstraints362);
        this.miscRunWithoutRunningShoesCheckBox = jCheckBox6 = new JCheckBox();
        ((Component)jCheckBox6).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox6, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.runWithoutRunningShoes.name"));
        jCheckBox6.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.runWithoutRunningShoes.toolTipText"));
        GridBagConstraints gridBagConstraints363 = new GridBagConstraints();
        gridBagConstraints363.gridx = 3;
        gridBagConstraints363.gridy = 5;
        gridBagConstraints363.anchor = 17;
        jPanel.add((Component)jCheckBox6, gridBagConstraints363);
        this.miscFasterHPAndEXPBarsCheckBox = jCheckBox5 = new JCheckBox();
        ((Component)jCheckBox5).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox5, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.fasterHpAndExpBars.name"));
        jCheckBox5.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.fasterHpAndExpBars.toolTipText"));
        GridBagConstraints gridBagConstraints364 = new GridBagConstraints();
        gridBagConstraints364.gridx = 4;
        gridBagConstraints364.gridy = 5;
        gridBagConstraints364.anchor = 17;
        jPanel.add((Component)jCheckBox5, gridBagConstraints364);
        this.miscForceChallengeModeCheckBox = jCheckBox4 = new JCheckBox();
        ((Component)jCheckBox4).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox4, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.forceChallengeMode.name"));
        jCheckBox4.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.forceChallengeMode.toolTipText"));
        GridBagConstraints gridBagConstraints365 = new GridBagConstraints();
        gridBagConstraints365.gridx = 2;
        gridBagConstraints365.gridy = 3;
        gridBagConstraints365.anchor = 17;
        jPanel.add((Component)jCheckBox4, gridBagConstraints365);
        this.miscFastDistortionWorldCheckBox = jCheckBox3 = new JCheckBox();
        ((Component)jCheckBox3).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox3, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.fastDistortionWorld.name"));
        jCheckBox3.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.fastDistortionWorld.toolTipText"));
        GridBagConstraints gridBagConstraints366 = new GridBagConstraints();
        gridBagConstraints366.gridx = 1;
        gridBagConstraints366.gridy = 6;
        gridBagConstraints366.anchor = 17;
        jPanel.add((Component)jCheckBox3, gridBagConstraints366);
        this.miscUpdateRotomFormeTypingCheckBox = jCheckBox2 = new JCheckBox();
        ((Component)jCheckBox2).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox2, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.updateRotomFormeTyping.name"));
        jCheckBox2.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.updateRotomFormeTyping.toolTipText"));
        GridBagConstraints gridBagConstraints367 = new GridBagConstraints();
        gridBagConstraints367.gridx = 2;
        gridBagConstraints367.gridy = 6;
        gridBagConstraints367.anchor = 17;
        jPanel.add((Component)jCheckBox2, gridBagConstraints367);
        this.miscDisableLowHPMusicCheckBox = jCheckBox = new JCheckBox();
        ((Component)jCheckBox).setEnabled(false);
        this.$$$loadButtonText$$$(jCheckBox, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.disableLowHpMusic.name"));
        jCheckBox.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("CodeTweaks.disableLowHpMusic.toolTipText"));
        GridBagConstraints gridBagConstraints368 = new GridBagConstraints();
        gridBagConstraints368.gridx = 3;
        gridBagConstraints368.gridy = 6;
        gridBagConstraints368.anchor = 17;
        jPanel.add((Component)jCheckBox, gridBagConstraints368);
        JPanel jPanel153 = new JPanel();
        GridBagConstraints gridBagConstraints369 = new GridBagConstraints();
        gridBagConstraints369.gridx = 2;
        gridBagConstraints369.gridy = 1;
        gridBagConstraints369.fill = 2;
        jPanel2.add((Component)jPanel153, gridBagConstraints369);
        JPanel jPanel154 = new JPanel();
        GridBagConstraints gridBagConstraints370 = new GridBagConstraints();
        gridBagConstraints370.gridx = 1;
        gridBagConstraints370.gridy = 2;
        gridBagConstraints370.fill = 3;
        jPanel2.add((Component)jPanel154, gridBagConstraints370);
        JPanel jPanel155 = new JPanel();
        GridBagConstraints gridBagConstraints371 = new GridBagConstraints();
        gridBagConstraints371.gridx = 0;
        gridBagConstraints371.gridy = 1;
        gridBagConstraints371.fill = 2;
        jPanel2.add((Component)jPanel155, gridBagConstraints371);
        JPanel jPanel156 = new JPanel();
        GridBagConstraints gridBagConstraints372 = new GridBagConstraints();
        gridBagConstraints372.gridx = 0;
        gridBagConstraints372.gridy = 0;
        gridBagConstraints372.fill = 3;
        jPanel2.add((Component)jPanel156, gridBagConstraints372);
        this.openROMButton = jButton6 = new JButton();
        jButton6.setRequestFocusEnabled(false);
        this.$$$loadButtonText$$$(jButton6, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.openROMButton.text"));
        GridBagConstraints gridBagConstraints373 = new GridBagConstraints();
        gridBagConstraints373.gridx = 9;
        gridBagConstraints373.gridy = 1;
        gridBagConstraints373.gridwidth = 3;
        gridBagConstraints373.weightx = 0.3;
        gridBagConstraints373.fill = 2;
        gridBagConstraints373.insets = new Insets(0, 0, 10, 0);
        jPanel12.add((Component)jButton6, gridBagConstraints373);
        this.randomizeSaveButton = jButton5 = new JButton();
        this.$$$loadButtonText$$$(jButton5, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.randomizeSaveButton.text"));
        GridBagConstraints gridBagConstraints374 = new GridBagConstraints();
        gridBagConstraints374.gridx = 9;
        gridBagConstraints374.gridy = 2;
        gridBagConstraints374.gridwidth = 3;
        gridBagConstraints374.weightx = 0.3;
        gridBagConstraints374.fill = 2;
        gridBagConstraints374.insets = new Insets(0, 0, 10, 0);
        jPanel12.add((Component)jButton5, gridBagConstraints374);
        this.premadeSeedButton = jButton4 = new JButton();
        this.$$$loadButtonText$$$(jButton4, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.premadeSeedButton.text"));
        GridBagConstraints gridBagConstraints375 = new GridBagConstraints();
        gridBagConstraints375.gridx = 9;
        gridBagConstraints375.gridy = 3;
        gridBagConstraints375.gridwidth = 3;
        gridBagConstraints375.weightx = 0.3;
        gridBagConstraints375.fill = 2;
        gridBagConstraints375.insets = new Insets(0, 0, 10, 0);
        jPanel12.add((Component)jButton4, gridBagConstraints375);
        this.settingsButton = jButton3 = new JButton();
        this.$$$loadButtonText$$$(jButton3, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.settingsButton.text"));
        GridBagConstraints gridBagConstraints376 = new GridBagConstraints();
        gridBagConstraints376.gridx = 9;
        gridBagConstraints376.gridy = 4;
        gridBagConstraints376.gridwidth = 3;
        gridBagConstraints376.weightx = 0.3;
        gridBagConstraints376.fill = 2;
        jPanel12.add((Component)jButton3, gridBagConstraints376);
        this.websiteLinkLabel = jLabel4 = new JLabel();
        this.$$$loadLabelText$$$(jLabel4, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.websiteLinkLabel.text"));
        GridBagConstraints gridBagConstraints377 = new GridBagConstraints();
        gridBagConstraints377.gridx = 11;
        gridBagConstraints377.gridy = 6;
        gridBagConstraints377.anchor = 13;
        jPanel12.add((Component)jLabel4, gridBagConstraints377);
        this.versionLabel = jLabel3 = new JLabel();
        Font font = this.$$$getFont$$$(null, 1, -1, jLabel3.getFont());
        if (font != null) {
            jLabel3.setFont(font);
        }
        this.$$$loadLabelText$$$(jLabel3, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.versionLabel.text"));
        GridBagConstraints gridBagConstraints378 = new GridBagConstraints();
        gridBagConstraints378.gridx = 2;
        gridBagConstraints378.gridy = 6;
        gridBagConstraints378.gridwidth = 7;
        gridBagConstraints378.anchor = 17;
        jPanel12.add((Component)jLabel3, gridBagConstraints378);
        JPanel jPanel157 = new JPanel();
        GridBagConstraints gridBagConstraints379 = new GridBagConstraints();
        gridBagConstraints379.gridx = 0;
        gridBagConstraints379.gridy = 3;
        gridBagConstraints379.fill = 2;
        jPanel12.add((Component)jPanel157, gridBagConstraints379);
        JPanel jPanel158 = new JPanel();
        GridBagConstraints gridBagConstraints380 = new GridBagConstraints();
        gridBagConstraints380.gridx = 12;
        gridBagConstraints380.gridy = 3;
        gridBagConstraints380.fill = 2;
        jPanel12.add((Component)jPanel158, gridBagConstraints380);
        JPanel jPanel159 = new JPanel();
        GridBagConstraints gridBagConstraints381 = new GridBagConstraints();
        gridBagConstraints381.gridx = 10;
        gridBagConstraints381.gridy = 0;
        gridBagConstraints381.gridwidth = 2;
        gridBagConstraints381.fill = 3;
        jPanel12.add((Component)jPanel159, gridBagConstraints381);
        JPanel jPanel160 = new JPanel();
        GridBagConstraints gridBagConstraints382 = new GridBagConstraints();
        gridBagConstraints382.gridx = 7;
        gridBagConstraints382.gridy = 9;
        gridBagConstraints382.fill = 3;
        jPanel12.add((Component)jPanel160, gridBagConstraints382);
        this.gameMascotLabel = jLabel2 = new JLabel();
        jLabel2.setIcon(new ImageIcon(this.getClass().getResource("/com/dabomstew/pkrandom/newgui/emptyIcon.png")));
        jLabel2.setText("");
        GridBagConstraints gridBagConstraints383 = new GridBagConstraints();
        gridBagConstraints383.gridx = 7;
        gridBagConstraints383.gridy = 1;
        gridBagConstraints383.gridheight = 4;
        gridBagConstraints383.weightx = 0.1;
        gridBagConstraints383.fill = 2;
        jPanel12.add((Component)jLabel2, gridBagConstraints383);
        this.saveSettingsButton = jButton2 = new JButton();
        ((Component)jButton2).setEnabled(false);
        this.$$$loadButtonText$$$(jButton2, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.saveSettingsButton.text"));
        jButton2.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.saveSettingsButton.toolTipText"));
        GridBagConstraints gridBagConstraints384 = new GridBagConstraints();
        gridBagConstraints384.gridx = 5;
        gridBagConstraints384.gridy = 4;
        gridBagConstraints384.weightx = 0.1;
        gridBagConstraints384.fill = 2;
        jPanel12.add((Component)jButton2, gridBagConstraints384);
        this.loadSettingsButton = jButton = new JButton();
        ((Component)jButton).setEnabled(false);
        this.$$$loadButtonText$$$(jButton, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.loadSettingsButton.text"));
        jButton.setToolTipText(ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.loadSettingsButton.toolTipText"));
        GridBagConstraints gridBagConstraints385 = new GridBagConstraints();
        gridBagConstraints385.gridx = 4;
        gridBagConstraints385.gridy = 4;
        gridBagConstraints385.weightx = 0.1;
        gridBagConstraints385.fill = 2;
        jPanel12.add((Component)jButton, gridBagConstraints385);
        JPanel jPanel161 = new JPanel();
        GridBagConstraints gridBagConstraints386 = new GridBagConstraints();
        gridBagConstraints386.gridx = 3;
        gridBagConstraints386.gridy = 2;
        gridBagConstraints386.weightx = 0.1;
        gridBagConstraints386.fill = 2;
        jPanel12.add((Component)jPanel161, gridBagConstraints386);
        JPanel jPanel162 = new JPanel();
        GridBagConstraints gridBagConstraints387 = new GridBagConstraints();
        gridBagConstraints387.gridx = 6;
        gridBagConstraints387.gridy = 2;
        gridBagConstraints387.weightx = 0.2;
        gridBagConstraints387.fill = 2;
        jPanel12.add((Component)jPanel162, gridBagConstraints387);
        JPanel jPanel163 = new JPanel();
        GridBagConstraints gridBagConstraints388 = new GridBagConstraints();
        gridBagConstraints388.gridx = 8;
        gridBagConstraints388.gridy = 2;
        gridBagConstraints388.weightx = 0.1;
        gridBagConstraints388.fill = 2;
        jPanel12.add((Component)jPanel163, gridBagConstraints388);
        JPanel jPanel164 = new JPanel();
        GridBagConstraints gridBagConstraints389 = new GridBagConstraints();
        gridBagConstraints389.gridx = 2;
        gridBagConstraints389.gridy = 5;
        gridBagConstraints389.fill = 3;
        jPanel12.add((Component)jPanel164, gridBagConstraints389);
        this.wikiLinkLabel = jLabel = new JLabel();
        jLabel.setHorizontalAlignment(10);
        this.$$$loadLabelText$$$(jLabel, ResourceBundle.getBundle("com/dabomstew/pkrandom/newgui/Bundle").getString("GUI.wikiLinkLabel.text"));
        GridBagConstraints gridBagConstraints390 = new GridBagConstraints();
        gridBagConstraints390.gridx = 10;
        gridBagConstraints390.gridy = 6;
        gridBagConstraints390.anchor = 13;
        gridBagConstraints390.insets = new Insets(0, 0, 0, 10);
        jPanel12.add((Component)jLabel, gridBagConstraints390);
        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton63);
        buttonGroup.add(jRadioButton66);
        buttonGroup.add(jRadioButton67);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton65);
        buttonGroup.add(jRadioButton64);
        buttonGroup.add(jRadioButton62);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton61);
        buttonGroup.add(jRadioButton60);
        buttonGroup.add(jRadioButton59);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton56);
        buttonGroup.add(jRadioButton55);
        buttonGroup.add(jRadioButton54);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton58);
        buttonGroup.add(jRadioButton57);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton53);
        buttonGroup.add(jRadioButton52);
        buttonGroup.add(jRadioButton51);
        buttonGroup.add(jRadioButton50);
        buttonGroup.add(this.spSameTypeBaseRadioButton);
        buttonGroup.add(this.spTriangleRadioButton);
        buttonGroup.add(this.spNoEvoRadioButton);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton49);
        buttonGroup.add(jRadioButton48);
        buttonGroup.add(jRadioButton47);
        buttonGroup.add(jRadioButton46);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton45);
        buttonGroup.add(jRadioButton44);
        buttonGroup.add(jRadioButton43);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton42);
        buttonGroup.add(jRadioButton41);
        buttonGroup.add(jRadioButton40);
        buttonGroup.add(jRadioButton39);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton29);
        buttonGroup.add(jRadioButton28);
        buttonGroup.add(jRadioButton27);
        buttonGroup.add(jRadioButton26);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton25);
        buttonGroup.add(jRadioButton24);
        buttonGroup.add(jRadioButton23);
        buttonGroup.add(jRadioButton22);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton21);
        buttonGroup.add(jRadioButton20);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton19);
        buttonGroup.add(jRadioButton18);
        buttonGroup.add(jRadioButton17);
        buttonGroup.add(jRadioButton16);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton15);
        buttonGroup.add(jRadioButton14);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton13);
        buttonGroup.add(jRadioButton12);
        buttonGroup.add(jRadioButton11);
        buttonGroup.add(jRadioButton10);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton9);
        buttonGroup.add(jRadioButton8);
        buttonGroup.add(jRadioButton7);
        buttonGroup.add(jRadioButton6);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton5);
        buttonGroup.add(jRadioButton4);
        buttonGroup.add(jRadioButton3);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton38);
        buttonGroup.add(jRadioButton31);
        buttonGroup.add(jRadioButton30);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton37);
        buttonGroup.add(jRadioButton36);
        buttonGroup.add(jRadioButton35);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton34);
        buttonGroup.add(jRadioButton33);
        buttonGroup.add(jRadioButton32);
        buttonGroup = new ButtonGroup();
        buttonGroup.add(jRadioButton2);
        buttonGroup.add(jRadioButton);
    }

    public JComponent $$$getRootComponent$$$() {
        return this.mainPanel;
    }

    private Font $$$getFont$$$(String string, int n, int n2, Font font) {
        Font font2;
        if (font == null) {
            return null;
        }
        String string2 = string == null ? font.getName() : ((font2 = new Font(string, 0, 10)).canDisplay('a') && font2.canDisplay('1') ? string : font.getName());
        Font font3 = new Font(string2, n >= 0 ? n : font.getStyle(), n2 >= 0 ? n2 : font.getSize());
        boolean bl = System.getProperty("os.name", "").toLowerCase(Locale.ENGLISH).startsWith("mac");
        Font font4 = bl ? new Font(font3.getFamily(), font3.getStyle(), font3.getSize()) : new StyleContext().getFont(font3.getFamily(), font3.getStyle(), font3.getSize());
        return font4 instanceof FontUIResource ? font4 : new FontUIResource(font4);
    }

    private void $$$loadLabelText$$$(JLabel jLabel, String string) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean bl = false;
        char c = '\u0000';
        int n = -1;
        for (int i = 0; i < string.length(); ++i) {
            if (string.charAt(i) == '&') {
                if (++i == string.length()) break;
                if (!bl && string.charAt(i) != '&') {
                    bl = true;
                    c = string.charAt(i);
                    n = stringBuffer.length();
                }
            }
            stringBuffer.append(string.charAt(i));
        }
        jLabel.setText(stringBuffer.toString());
        if (bl) {
            jLabel.setDisplayedMnemonic(c);
            jLabel.setDisplayedMnemonicIndex(n);
        }
    }

    private void $$$loadButtonText$$$(AbstractButton abstractButton, String string) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean bl = false;
        char c = '\u0000';
        int n = -1;
        for (int i = 0; i < string.length(); ++i) {
            if (string.charAt(i) == '&') {
                if (++i == string.length()) break;
                if (!bl && string.charAt(i) != '&') {
                    bl = true;
                    c = string.charAt(i);
                    n = stringBuffer.length();
                }
            }
            stringBuffer.append(string.charAt(i));
        }
        abstractButton.setText(stringBuffer.toString());
        if (bl) {
            abstractButton.setMnemonic(c);
            abstractButton.setDisplayedMnemonicIndex(n);
        }
    }

}
