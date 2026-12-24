from networktables import NetworkTablesInstance
from ultralytics import YOLO
import numpy
import Unk

import cv2


def main() -> None:
    nt = NetworkTablesInstance.getDefault()
    nt.setServerTeam(7553)
    nt.startClient("ObjClient")

    data_table = nt.getTable("CameraDataTable")

    caps: list[cv2.VideoCapture] = [cv2.VideoCapture(0)]
    model = YOLO("yolov8n.pt")

    while True:
        for c in caps:
            update(model, c)

        cv2.waitKey(60)

    for c in caps:
        c.release()


def update(yolo: YOLO, cap: cv2.VideoCapture):

    ret, frame = cap.read()

    if not ret:
        return

    # drawing

    for result in yolo.predict(frame):
        boxes = result.boxes.xyxy.cpu().numpy().astype(int)
        # names = result.names

        data = zip(boxes)

        for ((x1, y1, x2, y2),) in data:
            cv2.rectangle(frame, (x1, y1), (x2, y2), (255, 0, 0, 125), 2)

    cv2.imshow("test", frame)
